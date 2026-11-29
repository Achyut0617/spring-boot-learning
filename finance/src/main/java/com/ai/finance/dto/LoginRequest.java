package com.ai.finance.dto;


public class LoginRequest {
	private String email;
	private String password;
	
	public LoginRequest(String email, String passw) {
		this.email = email;
		this.password = passw;
	}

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
