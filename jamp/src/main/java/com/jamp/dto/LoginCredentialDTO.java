package com.jamp.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class LoginCredentialDTO {

	@NotNull @NotBlank(message = "User name cannot be empty")
	private String username;
	@NotNull @NotBlank(message = "Password cannot be empty")
	private String password;
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
}
