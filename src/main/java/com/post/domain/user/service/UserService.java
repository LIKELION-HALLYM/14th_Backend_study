package com.post.domain.user.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.post.domain.user.dto.request.SignUpRequest;
import com.post.domain.user.dto.response.SignUpResponse;
import com.post.domain.user.entity.User;
import com.post.domain.user.repository.UserRepository;
import com.post.global.exception.BusinessException;
import com.post.global.exception.ErrorCode;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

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

}
