package com.danieldonato.notificationservice.service;

import com.danieldonato.notificationservice.dto.SendNotificationToUserDTO;
import com.danieldonato.notificationservice.dto.StartNotificationDTO;
import com.danieldonato.notificationservice.entity.NotificationRecordEntity;
import com.danieldonato.notificationservice.entity.UserEntity;
import com.danieldonato.notificationservice.entity.enums.NotificationRecordStatusEnum;
import com.danieldonato.notificationservice.repository.NotificationRecordRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private final RabbitTemplate rabbitTemplate;
    private final UserService userService;
    private final NotificationRecordRepository notificationRecordRepository;
    private final NotificationUserStatusService notificationUserStatusService;

    @Transactional
    public void sendNotificationToUser(SendNotificationToUserDTO dto) {
        NotificationRecordEntity notification = NotificationRecordEntity.builder()
                .title(dto.title())
                .notificationText(dto.text())
                .from(dto.from())
                .status(NotificationRecordStatusEnum.PROCESSING)
                .build();
        notification = notificationRecordRepository.save(notification);

        rabbitTemplate.convertAndSend("notification-exchange", "notification-key", new StartNotificationDTO(notification, dto.userId()));
    }
}
