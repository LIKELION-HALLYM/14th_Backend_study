package com.post.domain.user.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.post.domain.user.dto.request.LoginRequest;
import com.post.domain.user.dto.request.SignUpRequest;
import com.post.domain.user.dto.response.LoginResponse;
import com.post.domain.user.dto.response.SignUpResponse;
import com.post.domain.user.entity.User;
import com.post.domain.user.repository.UserRepository;
import com.post.global.exception.BusinessException;
import com.post.global.exception.ErrorCode;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private static final int MAX_INACTIVE_SESSION_TIME = 60 * 60;

	@Transactional
	public SignUpResponse createUser(SignUpRequest request) {

		if(userRepository.existsUserByEmail(request.email())){
			throw new BusinessException(ErrorCode.USER_ALREADY_EXISTS);
		}

		String encodePassword = passwordEncoder.encode(request.password());

		User newUser = User.createUser(
			request.email(),
			encodePassword
		);

		userRepository.save(newUser);

		return SignUpResponse.of(newUser);
	}
	@Transactional(readOnly = true)
	public LoginResponse login(LoginRequest request, HttpSession session) {
		User user = userRepository.findByEmail(request.email())
			.orElseThrow(()->new BusinessException(ErrorCode.USER_NOT_FOUND));
		if(!passwordEncoder.matches(request.password(), user.getPassword())){
			throw new BusinessException(ErrorCode.INVALID_PASSWORD);
		}

		session.setAttribute("user", user);
		session.setMaxInactiveInterval(MAX_INACTIVE_SESSION_TIME);

		return LoginResponse.from(user);
	}



}
