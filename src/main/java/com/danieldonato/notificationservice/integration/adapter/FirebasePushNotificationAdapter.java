package com.danieldonato.notificationservice.integration.adapter;

import com.danieldonato.notificationservice.entity.NotificationRecordEntity;
import com.danieldonato.notificationservice.entity.UserEntity;
import com.danieldonato.notificationservice.integration.port.EmailNotification;
import com.danieldonato.notificationservice.integration.port.PushNotificationPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class FirebasePushNotificationAdapter implements PushNotificationPort {
    @Override
    public boolean sendPushNotification(NotificationRecordEntity notificationRecord, UserEntity entity) {
        log.info("A very trusty e not fake integration to firebase");
        return true;
    }
}
