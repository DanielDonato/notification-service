package com.danieldonato.notificationservice.integration.port;

import com.danieldonato.notificationservice.entity.NotificationRecordEntity;
import com.danieldonato.notificationservice.entity.UserEntity;

public interface PushNotificationPort {

    boolean sendPushNotification(NotificationRecordEntity notificationRecord, UserEntity entity);

}
