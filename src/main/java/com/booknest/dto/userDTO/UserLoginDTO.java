package com.booknest.dto.userDTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

public class UserLoginDTO {
		
	@Email
	@NotBlank(message="Email is not be Empty !")
	private String email;
	
	
	@NotBlank(message="Password is not be Empty !")
	private String password;
	
	
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}



}
