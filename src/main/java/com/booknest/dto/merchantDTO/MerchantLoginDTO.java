package com.booknest.dto.merchantDTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class MerchantLoginDTO {

	@NotBlank(message="Enter Email")
	@Email
	private String merchantEmail;

	@NotBlank(message="Enter Password")
	private String password;
	
	
	
	public void setMerchantEmail(String email) {
		this.merchantEmail = email.trim();
	}
	
	public String getMerchantEmail() {
		return merchantEmail;
	}
	
	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	
}
