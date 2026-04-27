package com.danieldonato.notificationservice.entity;

import com.danieldonato.notificationservice.entity.enums.NotificationChannelEnum;
import com.danieldonato.notificationservice.entity.enums.NotificationUserStatusEnum;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationUserStatusEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;
    @ManyToOne()
    @JoinColumn(name = "notification_id")
    private NotificationRecordEntity notification;
    private NotificationChannelEnum channel;
    private NotificationUserStatusEnum status;
    private short retryCount;

    public void increaseRetryCount() {
        retryCount++;
    }



    public static NotificationUserStatusEntity from(NotificationRecordEntity notificationRecord, UserEntity user, NotificationChannelEnum channel, NotificationUserStatusEnum status) {
        return NotificationUserStatusEntity.builder()
                .id(null)
                .user(user)
                .notification(notificationRecord)
                .channel(channel)
                .status(status)
                .retryCount((short) 1)
                .build();
    }
}
