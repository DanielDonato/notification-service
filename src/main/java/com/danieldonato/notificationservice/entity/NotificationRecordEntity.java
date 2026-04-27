package com.danieldonato.notificationservice.entity;

import com.danieldonato.notificationservice.entity.enums.NotificationChannelEnum;
import com.danieldonato.notificationservice.entity.enums.NotificationRecordStatusEnum;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationRecordEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String notificationText;
    private String from;
    private List<NotificationChannelEnum> channels;
    private NotificationRecordStatusEnum status;
    @CreatedDate
    private LocalDateTime createdAt;

}
