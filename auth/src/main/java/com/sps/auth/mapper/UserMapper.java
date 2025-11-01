package com.sps.auth.mapper;

import com.sps.auth.dto.CreateUserDto;
import com.sps.auth.entity.User;

import java.time.LocalDateTime;

public class UserMapper {
    public static void mapCreateUserDtoToUser(User user, CreateUserDto createUserDto){
        user.setUsername(createUserDto.getUsername());
        user.setEmail(createUserDto.getEmail());
        user.setMobileNumber(createUserDto.getMobileNumber());
        user.setName(createUserDto.getName());
        user.setCreatedAt(LocalDateTime.now());
    }
}
