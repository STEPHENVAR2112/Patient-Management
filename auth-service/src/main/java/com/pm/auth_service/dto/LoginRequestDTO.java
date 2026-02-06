package com.pm.auth_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginRequestDTO {
	
	@NotBlank(message = "email is required")
	@Email(message = "email should be a vaild email")
	private String email;
	
	@NotBlank(message = "password is required")
	@Size(min = 8,message = "minimum size of 8 characters")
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
