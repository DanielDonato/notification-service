package com.danieldonato.notificationservice.service;

import com.danieldonato.notificationservice.entity.UserEntity;
import com.danieldonato.notificationservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<UserEntity> findUserById(List<Long> ids) {
        return userRepository.findAllById(ids);
    }

}
