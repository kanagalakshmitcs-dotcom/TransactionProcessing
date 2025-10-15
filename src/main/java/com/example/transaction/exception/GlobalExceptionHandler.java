package com.example.transaction.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.validation.ConstraintViolationException;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(UsernameNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleUsernameNotFound(UsernameNotFoundException ex)
	{
		ErrorResponse error=new ErrorResponse(LocalDateTime.now(),
	            HttpStatus.UNAUTHORIZED.value(),
	            "NOT_FOUND",
	            ex.getMessage());
		
		return new ResponseEntity<>(error,HttpStatus.UNAUTHORIZED);		
	}
	
	@ExceptionHandler(BadCredentialsException.class)
	public ResponseEntity<ErrorResponse> handleBadCredentialsException(BadCredentialsException ex)
	{
		ErrorResponse error=new ErrorResponse(LocalDateTime.now(),
	            HttpStatus.UNAUTHORIZED.value(),
	            "INVALID CREDENTIALS",
	            ex.getMessage());
		
		return new ResponseEntity<>(error,HttpStatus.UNAUTHORIZED);		
	}
	
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException ex)
	{
		ErrorResponse error=new ErrorResponse(LocalDateTime.now(),
	            HttpStatus.NOT_FOUND.value(),
	            "NOT_FOUND",
	            ex.getMessage());
		
		return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);		
	}
	
	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<ErrorResponse> handleConstraintViolationException(ConstraintViolationException ex)
	{
		ErrorResponse error=new ErrorResponse(LocalDateTime.now(),HttpStatus.BAD_REQUEST.value(),"BAD REQUEST",ex.getMessage());
		
		return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ErrorResponse> handleIllegalArgumentException(IllegalArgumentException ex)
	{
		ErrorResponse resp=new ErrorResponse(LocalDateTime.now(),HttpStatus.BAD_REQUEST.value(),"INVALID_ARGUMENT",ex.getMessage());
		return new ResponseEntity<>(resp,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(InsufficientPrivilegesException.class)
	public ResponseEntity<ErrorResponse> handleInsufficientPrivilegesException(InsufficientPrivilegesException ex)
	{
		ErrorResponse errResp=new ErrorResponse(LocalDateTime.now(),HttpStatus.FORBIDDEN.value(),
				 "INSUFFICIENT_PRIVILEGES",ex.getMessage());
		
		return new ResponseEntity<>(errResp,HttpStatus.FORBIDDEN);		
	}

}
