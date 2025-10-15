package com.example.auth.controller;

import java.util.Arrays;

import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.auth.dto.AuthReponse;
import com.example.auth.dto.AuthRequest;
import com.example.auth.dto.UserDto;
import com.example.auth.entity.User;
import com.example.auth.service.UserService;
import com.example.auth.util.JwtUtil;
import com.example.auth.util.UserValidationUtil;

import ch.qos.logback.classic.Logger;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")

public class UserController {
	
	private static Logger logger = (Logger) LoggerFactory.getLogger(UserController.class);
	
	private final UserService userService;
	private final AuthenticationManager authenticationManager;
	private final UserDetailsService userDetailsService;
	private final JwtUtil jwtUtil;
	private final UserValidationUtil userValidationUtil;
	
	public UserController(UserService userService,AuthenticationManager authenticationManager,
			UserDetailsService userDetailsService,JwtUtil jwtUtil,UserValidationUtil userValidationUtil)
	{
		this.userService=userService;
		this.authenticationManager=authenticationManager;
		this.userDetailsService=userDetailsService;
		this.jwtUtil=jwtUtil;
		this.userValidationUtil=userValidationUtil;
	}
	
	@PostMapping("/register")
	public User registerUser(@RequestBody @Valid UserDto userDto)
	{
		userValidationUtil.validateRole(Arrays.asList("ROLE_ADMIN"));
		return userService.createUser(userDto.getUsername(), userDto.getPassword(), userDto.getRole(),userDto.getEmail());
	}
	
	@PostMapping("/authenticate")
	public ResponseEntity<?> createToken(@RequestBody AuthRequest authRequest) {
	    authenticationManager.authenticate(
	        new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
	    );
	    final UserDetails userDetails = userDetailsService.loadUserByUsername(authRequest.getUsername());
	    final String jwt = jwtUtil.generateToken(userDetails);
	    return ResponseEntity.ok(new AuthReponse(jwt));
	}
	

}
