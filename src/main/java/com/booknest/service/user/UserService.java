package com.booknest.service.user;

import com.booknest.dto.userDTO.UserEmailDTO;
import com.booknest.dto.userDTO.UserLoginDTO;
import com.booknest.dto.userDTO.UserRegisterDTO;
import com.booknest.model.User;

import jakarta.servlet.http.HttpSession;

public interface UserService {
	
		void registerNewUser(UserRegisterDTO dto);
		User authenticateUser( UserLoginDTO dto);
		void sendOTPOnEmail(UserEmailDTO dto, HttpSession session);
}
