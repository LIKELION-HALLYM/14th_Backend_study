package com.post.domain.user.dto.request;

public record LoginRequest(
	String email,
	String password
) {
}
