package com.danieldonato.notificationservice.integration.port;

import com.danieldonato.notificationservice.entity.NotificationRecordEntity;
import com.danieldonato.notificationservice.entity.UserEntity;

public interface EmailNotification {

    boolean sendEmailNotification(NotificationRecordEntity notificationRecord, UserEntity entity);

}
