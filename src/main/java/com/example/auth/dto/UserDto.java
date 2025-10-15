package com.example.auth.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserDto {
	
	@NotNull
	@Pattern(regexp="^[A-Za-z][A-Za-z0-9_]*$", message="username should contain only alphanumeric")
	@Size(min=3, max=100)
	private String username;

	@Override
	public String toString() {
		return "UserDto [username=" + username + ", password=" + password + ", email=" + email + ", role=" + role + "]";
	}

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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	@NotNull
	@Pattern(regexp="^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$")
	private String password;

	@NotNull
	@Pattern(regexp="^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]*$")
	@Size(max=100)
	private String email;
	
	@NotNull
	private String role;

}
