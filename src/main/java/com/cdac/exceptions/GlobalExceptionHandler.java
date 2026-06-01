package com.cdac.exceptions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleEmployeeNotFound(EmployeeNotFoundException ex){

        ErrorResponse error = new ErrorResponse(
                                  ex.getMessage(),
                                  HttpStatus.NOT_FOUND.value(),
                                  LocalDateTime.now());
      return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);

	}
	
	
	@ExceptionHandler(DuplicateEmployeeException.class)
	public ResponseEntity<ErrorResponse> handleDuplicateEmployeeEmail(
			DuplicateEmployeeException ex){
		
		ErrorResponse error = new ErrorResponse(
				ex.getMessage(),
				HttpStatus.CONFLICT.value(),
				LocalDateTime.now());
		return new ResponseEntity<>(error, HttpStatus.CONFLICT);
		
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidationErrors(
			MethodArgumentNotValidException ex){
		
		Map<String, String> errorsMap =  new HashMap<>();
		
		ex.getBindingResult().getFieldErrors()
		.forEach(fieldError -> errorsMap.put(
				 fieldError.getField(),
				 fieldError.getDefaultMessage()
				));
		return new ResponseEntity<>(errorsMap, HttpStatus.BAD_REQUEST);
		
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleDuplicateEmployeeEmail(
			Exception ex){
		
		ErrorResponse error = new ErrorResponse(
				ex.getMessage(),
				HttpStatus.INTERNAL_SERVER_ERROR.value(),
				LocalDateTime.now());
		return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
		
	}	

}