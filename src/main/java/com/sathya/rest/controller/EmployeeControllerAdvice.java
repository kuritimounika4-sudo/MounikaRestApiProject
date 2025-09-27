package com.sathya.rest.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sathya.rest.exception.EmployeeNotFoundException;
import com.sathya.rest.exception.IllegalDeptArgumentException;
import com.sathya.rest.models.ApiErrorResponse;

@RestControllerAdvice
public class EmployeeControllerAdvice {
	
	@ExceptionHandler(EmployeeNotFoundException.class)
	public  ResponseEntity<ApiErrorResponse> handleNotFound(EmployeeNotFoundException ex){
		ApiErrorResponse apiErrorResponse = new ApiErrorResponse();
		apiErrorResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
		apiErrorResponse.setMessage(ex.getMessage());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.header("error info", "The Employee Not Found")
				.body(apiErrorResponse);
		}
    
	@ExceptionHandler(IllegalDeptArgumentException.class)
	public  ResponseEntity<ApiErrorResponse> handleNotFound(IllegalDeptArgumentException ex){
		ApiErrorResponse apiErrorResponse = new ApiErrorResponse();
		apiErrorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
		apiErrorResponse.setMessage(ex.getMessage());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.header("error info", "The Dept is not valid")
				.body(apiErrorResponse);	
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
      public  ResponseEntity<Map<String, String>> 
	      handleNotArgument(MethodArgumentNotValidException ex){
		 Map<String, String> errors = new HashMap<>();
		 
		 //collect field errors
		 
		 ex.getBindingResult()
		 .getAllErrors()
		 .forEach(error -> {
			 String fileName = ((FieldError) error).getField();
			 String message = error.getDefaultMessage();
			 errors.put(fileName, message);
		 });
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.header("error info","validations are fail")
					.body(errors);
	}
	
	
	
}
