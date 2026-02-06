package com.pm.auth_service.controller;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import com.pm.auth_service.dto.LoginRequestDTO;
import com.pm.auth_service.dto.LoginResponseDTO;
import com.pm.auth_service.service.AuthService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
public class AuthController {
	
	private AuthService authService;
	
	
	
	public AuthController(AuthService authService) {
		this.authService = authService;
	}



	@Operation(summary="generate token on user login")
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDTO> login(
			@RequestBody @Valid LoginRequestDTO loginRequestDTO){
		Optional<String> tokenOptional = authService.authenticate(loginRequestDTO);
		if(tokenOptional.isEmpty()) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
			
		}
		return ResponseEntity.ok(new LoginResponseDTO(tokenOptional.get()));
	}
	
	@Operation(summary = "validate the token")
	@GetMapping("/validate")
	public ResponseEntity<Void> validate(@RequestHeader("Authorization") String authHeader){
		if(authHeader==null||!authHeader.startsWith("Bearer "))
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
		return (authService.validate(authHeader.substring(7)))?  ResponseEntity.ok().build(): ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	}
}
