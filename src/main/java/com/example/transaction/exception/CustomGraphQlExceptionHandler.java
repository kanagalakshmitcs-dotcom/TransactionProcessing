package com.example.transaction.exception;

import java.util.Map;

import org.springframework.graphql.data.method.annotation.GraphQlExceptionHandler;
import org.springframework.web.bind.annotation.ControllerAdvice;

import graphql.GraphQLError;
import graphql.GraphqlErrorBuilder;

@ControllerAdvice
public class CustomGraphQlExceptionHandler {

	@GraphQlExceptionHandler
    public GraphQLError handleInsufficientPrivilegesException(InsufficientPrivilegesException ex) {
        return GraphqlErrorBuilder.newError()
            .message("Insufficient privileges: " + ex.getMessage())
            .extensions(Map.of("code", "FORBIDDEN"))
            .build();
    }
	
	@GraphQlExceptionHandler
	public GraphQLError handleResourceNotFoundException(ResourceNotFoundException ex)
	{
		return GraphqlErrorBuilder.newError()
				.message("Resource Not Found" + ex.getMessage())
				.extensions(Map.of("Code","NOT_FOUND")).build();
		
	}

  
}
