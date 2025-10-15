package com.example.transaction.exception;

public class InsufficientPrivilegesException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public InsufficientPrivilegesException(String message)
	{
		super(message);
	}

}
