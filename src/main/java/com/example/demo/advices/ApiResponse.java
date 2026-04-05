package com.example.demo.advices;

import java.time.LocalDateTime;

import lombok.Data;


@Data
public class ApiResponse<T> {
	
	private LocalDateTime timestamp;
	private ApiError error;
	private T data;
	
	public ApiResponse() {
		this.timestamp = LocalDateTime.now();
	}
	
	public ApiResponse(T data) {
		this();
		this.data = data;
	}
	
	public ApiResponse(ApiError error) {
		this();
		this.error = error;
	}
	
}
