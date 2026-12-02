package com.leetjourney.user_service.services;

import com.leetjourney.user_service.DTO.UserDto;
import com.leetjourney.user_service.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }
    public UserDto createUser(UserDto userDto) {
        log.info("User creating");


        return userDto;

    }
}
