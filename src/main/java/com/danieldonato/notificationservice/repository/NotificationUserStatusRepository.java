package com.danieldonato.notificationservice.repository;

import com.danieldonato.notificationservice.entity.NotificationUserStatusEntity;
import com.danieldonato.notificationservice.entity.enums.NotificationUserStatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NotificationUserStatusRepository extends JpaRepository<NotificationUserStatusEntity, Long> {

    Optional<NotificationUserStatusEntity> findByNotificationIdAndUserIdAndStatusIn(Long notificationId, Long userId, List<NotificationUserStatusEnum> status);
}
