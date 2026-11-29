package com.ai.finance.conntrollers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ai.finance.dto.AuthResponse;
import com.ai.finance.dto.LoginRequest;
import com.ai.finance.dto.RegisterRequest;
import com.ai.finance.services.AuthService;

@RequestMapping("/api/auth")
@RestController
public class AuthController {
	private AuthService authServ;
	
	@PostMapping("/register")
	public AuthResponse register(@RequestBody RegisterRequest request ) {
		return authServ.register(request);
	}
	
	@PostMapping("/login")
	public AuthResponse login (@RequestBody LoginRequest request) {
		return authServ.login(request);
	}
}
