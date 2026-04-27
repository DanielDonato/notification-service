package com.danieldonato.notificationservice.entity.enums;

import java.util.List;

public enum NotificationUserStatusEnum {

    CREATED,
    SENT,
    RETRY,
    FAILED;



    public static final List<NotificationUserStatusEnum> nonFinishedStatus = List.of(
            CREATED, RETRY
    );
}
