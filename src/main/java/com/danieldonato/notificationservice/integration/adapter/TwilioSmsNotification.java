package com.danieldonato.notificationservice.integration.adapter;

import com.danieldonato.notificationservice.entity.NotificationRecordEntity;
import com.danieldonato.notificationservice.entity.UserEntity;
import com.danieldonato.notificationservice.integration.port.SmsNotificationPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class TwilioSmsNotification implements SmsNotificationPort {
    @Override
    public boolean sendSmsNotification(NotificationRecordEntity notificationRecord, UserEntity entity) {
        log.info("A very trusty e not fake integration to Twilio");
        return true;
    }
}
