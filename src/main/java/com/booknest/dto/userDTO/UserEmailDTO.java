package com.booknest.dto.userDTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


public class UserEmailDTO {
	
	 @NotBlank(message = "Email must not be blank")
	 @Email(message = "Invalid email format")
	private String email; //UserEmail


	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}
