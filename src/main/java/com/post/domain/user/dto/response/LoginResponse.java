package com.post.domain.user.dto.response;

import com.post.domain.user.entity.User;

public record LoginResponse(
	Long id,
	String email
) {
	public static LoginResponse from(User user) {
		return new LoginResponse(
			user.getId(),
			user.getEmail()
		);
	}
}
