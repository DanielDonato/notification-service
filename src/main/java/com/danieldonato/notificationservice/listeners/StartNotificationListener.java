package com.danieldonato.notificationservice.listeners;

import com.danieldonato.notificationservice.dto.StartNotificationDTO;
import com.danieldonato.notificationservice.entity.NotificationRecordEntity;
import com.danieldonato.notificationservice.entity.NotificationUserStatusEntity;
import com.danieldonato.notificationservice.entity.UserEntity;
import com.danieldonato.notificationservice.entity.enums.NotificationUserStatusEnum;
import com.danieldonato.notificationservice.integration.port.EmailNotification;
import com.danieldonato.notificationservice.integration.port.PushNotificationPort;
import com.danieldonato.notificationservice.integration.port.SmsNotificationPort;
import com.danieldonato.notificationservice.service.NotificationUserStatusService;
import com.danieldonato.notificationservice.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

import static com.danieldonato.notificationservice.entity.enums.NotificationChannelEnum.*;

@Slf4j
@Component
@RequiredArgsConstructor
public class StartNotificationListener {

    private final EmailNotification emailNotification;
    private final PushNotificationPort pushNotificationPort;
    private final SmsNotificationPort smsNotificationPort;
    private final UserService userService;
    private final NotificationUserStatusService notificationUserStatusService;

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(value = "notification-queue", durable = "true"),
            exchange = @Exchange(value = "notification-exchange"),
            key = "notification-key"
    ))
    public void consumeNotification(StartNotificationDTO dto) {
        log.info("Receiving notification to process: {}", dto);
        NotificationRecordEntity notificationRecord = dto.notificationRecord();
        List<UserEntity> users = userService.findUserById(dto.userId());
        List<NotificationUserStatusEntity> userStatus = new ArrayList<>();
        for (UserEntity user : users) {
            if(notificationRecord.getChannels().contains(EMAIL)) {
                boolean result = emailNotification.sendEmailNotification(notificationRecord, user);
                userStatus.add(NotificationUserStatusEntity.from(notificationRecord, user, EMAIL, result ? NotificationUserStatusEnum.SENT : NotificationUserStatusEnum.RETRY));
            }
            if(notificationRecord.getChannels().contains(PUSH_NOTIFICATION)) {
                boolean result = pushNotificationPort.sendPushNotification(notificationRecord, user);
                userStatus.add(NotificationUserStatusEntity.from(notificationRecord, user, PUSH_NOTIFICATION, result ? NotificationUserStatusEnum.SENT : NotificationUserStatusEnum.RETRY));
            }
            if(notificationRecord.getChannels().contains(SMS)) {
                boolean result = smsNotificationPort.sendSmsNotification(notificationRecord, user);
                userStatus.add(NotificationUserStatusEntity.from(notificationRecord, user, EMAIL, result ? NotificationUserStatusEnum.SENT : NotificationUserStatusEnum.RETRY));
            }
        }
        notificationUserStatusService.saveAll(userStatus);
    }
}
