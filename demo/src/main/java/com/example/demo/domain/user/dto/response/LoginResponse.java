package com.example.demo.domain.user.dto.response;

import com.example.demo.domain.user.entity.UserEntity;

public record LoginResponse(
        Long id,
        String email,
        String token
) {
    public static LoginResponse of(UserEntity user, String token) {
        return new LoginResponse(user.getId(), user.getEmail(), token);
    }
}
