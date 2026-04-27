package com.danieldonato.notificationservice.dto;

import com.danieldonato.notificationservice.entity.NotificationRecordEntity;

import java.util.List;

public record StartNotificationDTO(
        NotificationRecordEntity notificationRecord,
        List<Long> userId) {
}
