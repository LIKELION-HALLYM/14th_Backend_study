package com.post.domain.user.dto.response;

import com.post.domain.user.entity.User;

public record SignUpResponse(
	Long id,
	String email
) {
	public static SignUpResponse of(User user) {
		return new SignUpResponse(
			user.getId(),
			user.getEmail()
		);
	}
}
