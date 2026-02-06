package com.pm.patient_service.exception;

public class EmailExistsException extends RuntimeException {

	public EmailExistsException(String message) {
		super(message);
	}
	
}
