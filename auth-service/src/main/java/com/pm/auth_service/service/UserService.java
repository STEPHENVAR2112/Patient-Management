package com.pm.auth_service.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.pm.auth_service.model.Users;
import com.pm.auth_service.repository.UserRepository;

@Service
public class UserService {
	
	private UserRepository userRepo;
	
	
	
	public UserService(UserRepository userRepo) {
		this.userRepo = userRepo;
	}



	public Optional<Users> findByEmail(String email){
		return userRepo.findByEmail(email);
	}
}
