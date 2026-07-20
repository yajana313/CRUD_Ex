package com.gvp.unit2.exception;

/** 2.3 Exception Handling - thrown by the service layer, translated to HTTP 404 by GlobalExceptionHandler. */
public class ResourceNotFoundException extends RuntimeException {

	public ResourceNotFoundException(String message) {
		super(message);
	}
}
