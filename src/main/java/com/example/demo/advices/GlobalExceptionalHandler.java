package com.example.demo.advices;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionalHandler {
	
	
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<ApiError> handleException(RuntimeException exception) {
		
		ApiError error = new ApiError();
		error.setError(exception.getMessage());
		error.setStatus(HttpStatus.BAD_REQUEST);
		
		return new ResponseEntity<>(error, error.getStatus());
		
	}
	
}
