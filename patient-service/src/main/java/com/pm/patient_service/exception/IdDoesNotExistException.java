package com.pm.patient_service.exception;

public class IdDoesNotExistException extends RuntimeException{

	public IdDoesNotExistException(String message) {
		super(message);
	}
	
}
