package com.example.auth.controller;

import java.util.Arrays;
import java.util.List;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.example.auth.entity.User;
import com.example.auth.service.UserService;
import com.example.auth.util.UserValidationUtil;

import ch.qos.logback.classic.Logger;

@Controller
public class UserGraphQLController {
	private static Logger logger = (Logger) LoggerFactory.getLogger(UserGraphQLController.class);
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private UserValidationUtil userValidationUtil;
	
	@QueryMapping
	public User getUserByName(@Argument String username)
	{
	    logger.info("Inside controller - getByUserName QueryMapping");
		return userService.getByUsername(username);
	}
	
	@QueryMapping
	public List<User> getAllUser()
	{
		userValidationUtil.validateRole(Arrays.asList("ROLE_ADMIN"));
		return userService.getAllUsers();
	}
	
	@MutationMapping
	public User updateUser(@Argument Long id,@Argument String name)
	{
		userValidationUtil.validateRole(Arrays.asList("ROLE_ADMIN"));
		return userService.updateUserName(name, id);
	}

}
