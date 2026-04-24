package com.ai.finance.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ai.finance.dto.AuthResponse;
import com.ai.finance.dto.LoginRequest;
import com.ai.finance.dto.RegisterRequest;
import com.ai.finance.entity.User;
import com.ai.finance.reposities.userrepo;
import com.ai.finance.services.JwtService;


@Service
public class AuthService {
	
	private userrepo repo;
	private JwtService jwtServ;
	
	private PasswordEncoder passEncoder;
	
	public AuthResponse register (RegisterRequest request) {
		User user = new User(null, request.getName(), request.getEmail(),
				passEncoder.encode(request.getPassword()),"USER");
		repo.save(user);
		
		String token = jwtServ.generateToken(request.getEmail());
		return new AuthResponse(token);
	}
	
	public AuthResponse login(LoginRequest request) {
		User user = repo.findByEmail(request.getEmail())
				.orElseThrow(() -> new RuntimeException("User Not Found"));
		
		if (! passEncoder.matches(request.getPassword(), user.getPassword())) {
			throw new RuntimeException("Invalid Password");
		}
		
		String token = jwtServ.generateToken(user.getEmail());
		return new AuthResponse(token);
	}
	
}
