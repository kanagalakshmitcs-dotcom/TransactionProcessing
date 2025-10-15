package com.example.auth.dto;

public class AuthReponse {
	
	public AuthReponse(String jwt) {
		super();
		this.jwt = jwt;
	}

	public String getJwt() {
		return jwt;
	}

	public void setJwt(String jwt) {
		this.jwt = jwt;
	}

	public String jwt;
	
	
	

}
