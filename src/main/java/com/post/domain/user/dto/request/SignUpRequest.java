package com.post.domain.user.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record SignUpRequest(
	@Email
	String email,
	@NotBlank(message = "비밀번호를 입력해주세요")
	String password
) {
}
