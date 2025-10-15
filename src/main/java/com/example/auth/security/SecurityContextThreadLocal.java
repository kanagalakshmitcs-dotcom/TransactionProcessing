package com.example.auth.security;

import com.example.auth.dto.UserModel;

public class SecurityContextThreadLocal {
	
	private static final ThreadLocal<com.example.auth.dto.UserModel> userContext=new ThreadLocal<>();
	
	public static void setUserContext(UserModel u)
	{
		userContext.set(u);
	}
	
	public static UserModel getUserContext()
	{
		return userContext.get();
	}
	

}
