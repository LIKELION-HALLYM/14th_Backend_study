package com.example.demo.domain.user.service;

import com.example.demo.domain.user.dto.request.LoginRequest;
import com.example.demo.domain.user.dto.request.SignupRequest;
import com.example.demo.domain.user.dto.response.LoginResponse;
import com.example.demo.domain.user.dto.response.SignupResponse;
import com.example.demo.domain.user.entity.UserEntity;
import com.example.demo.domain.user.repository.UserRepository;
import com.example.demo.global.common.config.JwtTokenProvider;
import com.example.demo.global.common.exception.CustomException;
import com.example.demo.global.common.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    @Transactional
    public SignupResponse signup(SignupRequest sr) {
        if (userRepository.existsByEmail(sr.email())) {
            throw new CustomException(ErrorCode.DUPLICATE_EMAIL);
        }
        UserEntity user = userRepository.save(UserEntity.builder()
                .email(sr.email())
                .password(passwordEncoder.encode(sr.password()))
                .build());
        String token = jwtTokenProvider.createToken(user.getId(), user.getEmail());
        return SignupResponse.of(user, token);
    }

    public LoginResponse login(LoginRequest lr) {
        UserEntity user = userRepository.findByEmail(lr.email())
                .orElseThrow(() -> new CustomException(ErrorCode.USER_NOT_FOUND));

        if (!passwordEncoder.matches(lr.password(), user.getPassword())) {
            throw new CustomException(ErrorCode.INVALID_PASSWORD);
        }
        String token = jwtTokenProvider.createToken(user.getId(), user.getEmail());
        return LoginResponse.of(user, token);
    }
}
