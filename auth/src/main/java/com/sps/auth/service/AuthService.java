package com.sps.auth.service;

import com.sps.auth.config.security.JwtService;
import com.sps.auth.dto.CreateUserDto;
import com.sps.auth.entity.User;
import com.sps.auth.mapper.UserMapper;
import com.sps.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public void registerUser(CreateUserDto createUserDto){
        User user = new User();
        UserMapper.mapCreateUserDtoToUser(user, createUserDto);
        user.setPassword(passwordEncoder.encode(createUserDto.getPassword()));
        userRepository.save(user);
    }


    public String loginUser(User user) {
        String jwtToken = jwtService.generateToken(user.getUsername());
        return jwtToken;
    }
}
