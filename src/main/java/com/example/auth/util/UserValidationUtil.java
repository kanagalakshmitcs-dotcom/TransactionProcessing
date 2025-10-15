package com.example.auth.util;

import java.util.List;

import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.example.auth.dto.UserModel;
import com.example.auth.security.SecurityContextThreadLocal;
import com.example.transaction.exception.InsufficientPrivilegesException;

import ch.qos.logback.classic.Logger;

@Component
public class UserValidationUtil {
	
	private Logger LOGGER = (Logger) LoggerFactory.getLogger(UserValidationUtil.class);
	
	public boolean validateRole(List<String> requiredRoles ) throws InsufficientPrivilegesException
	{
		UserModel um = SecurityContextThreadLocal.getUserContext();
		LOGGER.info("UserModel :"+um.toString());
		
		List<String> userRoles = um.getRoles();
		
		boolean match = userRoles.stream().anyMatch(requiredRoles ::contains);
		
		if(!match)
		{
			throw new InsufficientPrivilegesException("Insufficent Privileges");	
		}
		
		return match;
	}

}
