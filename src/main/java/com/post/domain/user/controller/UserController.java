package com.post.domain.user.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.post.domain.user.dto.request.SignUpRequest;
import com.post.domain.user.dto.response.SignUpResponse;
import com.post.domain.user.service.UserService;
import com.post.global.common.dto.SuccessResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserController {

	private final UserService userService;

	@PostMapping("/signup")
	public SuccessResponse<SignUpResponse> createUser(@Valid @RequestBody SignUpRequest signUpRequest) {
		return SuccessResponse.created(userService.createUser(signUpRequest));
	}
}
