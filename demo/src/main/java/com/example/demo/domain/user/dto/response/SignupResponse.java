package com.example.demo.domain.user.dto.response;

import com.example.demo.domain.user.entity.UserEntity;

public record SignupResponse(
        Long id,
        String email,
        String token
) {
    public static SignupResponse of(UserEntity user, String token) {
        return new SignupResponse(user.getId(), user.getEmail(), token);
    }
}
