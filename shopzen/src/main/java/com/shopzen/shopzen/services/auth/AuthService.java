package com.shopzen.shopzen.services.auth;

import com.shopzen.shopzen.dto.SignupRequest;
import com.shopzen.shopzen.dto.UserDto;

public interface AuthService {
	UserDto createUser(SignupRequest signupRequest);
	boolean hasUserWithEmail(String email);
	

}
