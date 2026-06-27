package com.example.demo.TaskManagement.controller.Login;

public class LoginResponse {

	String token;

	public LoginResponse(String token) {
		super();
		this.token = token;
	}

	public String getToken() {
		return token;
	}
}
