package com.vijay.www.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(JobNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public String handleJobNotFoundException(JobNotFoundException ex) {
		return ex.getMessage();
	}
	
	@ExceptionHandler(DuplicateApplicationException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public String handleDuplicateApplication(DuplicateApplicationException ex) {
	    return ex.getMessage();
	}
	
	@ExceptionHandler(IllegalArgumentException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public String handleInvalidStatus(IllegalArgumentException ex) {
	    return ex.getMessage();
	}

}
