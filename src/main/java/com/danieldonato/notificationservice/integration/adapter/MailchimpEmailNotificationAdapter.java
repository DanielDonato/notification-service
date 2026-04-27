package com.danieldonato.notificationservice.integration.adapter;

import com.danieldonato.notificationservice.entity.NotificationRecordEntity;
import com.danieldonato.notificationservice.entity.UserEntity;
import com.danieldonato.notificationservice.integration.port.EmailNotification;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class MailchimpEmailNotificationAdapter implements EmailNotification {
    @Override
    public boolean sendEmailNotification(NotificationRecordEntity notificationRecord, UserEntity entity) {
        log.info("A very trusty e not fake integration to mailchimp");
        return true;
    }
}
