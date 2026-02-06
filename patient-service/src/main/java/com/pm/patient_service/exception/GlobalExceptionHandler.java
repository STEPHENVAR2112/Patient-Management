package com.pm.patient_service.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String,String>> handleValidationExceptions(MethodArgumentNotValidException ex){
		Map errors = new HashMap<String, String>();
		ex.getBindingResult().getFieldErrors().forEach(
				error->errors.put(error.getField(), error.getDefaultMessage()));
		return ResponseEntity.badRequest().body(errors);
	}
	@ExceptionHandler(EmailExistsException.class)
	public ResponseEntity<Map<String,String>> handleEmailExistsExceptions(EmailExistsException ex){
		Map error = new HashMap<String, String>();
		error.put("email", ex.getMessage());
		return ResponseEntity.badRequest().body(error);
	}
	@ExceptionHandler(IdDoesNotExistException.class)
	public ResponseEntity<Map<String,String>> handleIdDoesNotExistExceptions(IdDoesNotExistException ex){
		Map error = new HashMap<String, String>();
		error.put("Id", ex.getMessage());
		return ResponseEntity.badRequest().body(error);
	}
}
