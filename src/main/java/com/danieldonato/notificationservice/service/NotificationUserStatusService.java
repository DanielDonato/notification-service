package com.danieldonato.notificationservice.service;

import com.danieldonato.notificationservice.entity.NotificationRecordEntity;
import com.danieldonato.notificationservice.entity.NotificationUserStatusEntity;
import com.danieldonato.notificationservice.entity.UserEntity;
import com.danieldonato.notificationservice.entity.enums.NotificationUserStatusEnum;
import com.danieldonato.notificationservice.repository.NotificationUserStatusRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class NotificationUserStatusService {

    private static final short MAX_RETRY = (short) 3;
    private final NotificationUserStatusRepository notificationUserStatusRepository;

    @Transactional
    public void insertNotification(NotificationRecordEntity notificationRecord, List<UserEntity> usersEntity, NotificationUserStatusEnum status) {
        List<NotificationUserStatusEntity> entities = usersEntity.stream().map(userEntity -> NotificationUserStatusEntity.builder()
                .id(null)
                .notification(notificationRecord)
                .user(userEntity)
                .status(status)
                .retryCount((short) 1).build()).toList();
        notificationUserStatusRepository.saveAll(entities);
    }

    @Transactional
    public void insertNotification(NotificationRecordEntity notificationRecord, UserEntity userEntity, NotificationUserStatusEnum status) {
        NotificationUserStatusEntity obj = NotificationUserStatusEntity.builder()
                .id(null)
                .notification(notificationRecord)
                .user(userEntity)
                .status(status)
                .retryCount((short) 1).build();

        notificationUserStatusRepository.save(obj);
    }

    public void updateNotificationStatus(NotificationRecordEntity notification, UserEntity user, boolean successSent) {
        Optional<NotificationUserStatusEntity> obj = notificationUserStatusRepository.findByNotificationIdAndUserIdAndStatusIn(notification.getId(), user.getId(), NotificationUserStatusEnum.nonFinishedStatus);
        if(obj.isEmpty()) {
            return;
        }
        NotificationUserStatusEntity notificationUserStatusEntity = obj.get();
        NotificationUserStatusEnum status;
        if(successSent) {
            status = NotificationUserStatusEnum.SENT;
        } else {

            status = notificationUserStatusEntity.getRetryCount() <= MAX_RETRY ? NotificationUserStatusEnum.RETRY : NotificationUserStatusEnum.FAILED;
        }
        notificationUserStatusEntity.setStatus(status);
        notificationUserStatusEntity.increaseRetryCount();
        notificationUserStatusRepository.save(notificationUserStatusEntity);
    }

    public void saveAll(List<NotificationUserStatusEntity> userStatus) {
        notificationUserStatusRepository.saveAll(userStatus);
    }
}
