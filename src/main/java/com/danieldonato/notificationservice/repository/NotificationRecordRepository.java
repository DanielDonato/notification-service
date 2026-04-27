package com.danieldonato.notificationservice.repository;

import com.danieldonato.notificationservice.entity.NotificationRecordEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificationRecordRepository extends JpaRepository<NotificationRecordEntity, Long> { }
