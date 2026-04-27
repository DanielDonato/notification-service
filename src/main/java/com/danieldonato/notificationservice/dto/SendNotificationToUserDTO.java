package com.danieldonato.notificationservice.dto;

import com.danieldonato.notificationservice.entity.enums.NotificationChannelEnum;

import java.util.List;

public record SendNotificationToUserDTO(
        List<Long> userId,
        String text,
        String title,
        String from,
        List<NotificationChannelEnum> channels
) { }
