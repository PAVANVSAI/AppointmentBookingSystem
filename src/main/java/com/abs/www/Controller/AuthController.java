package com.abs.www.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abs.www.Service.AuthService;
import com.abs.www.dto.RegistrationRequest;
import com.abs.www.dto.auth.AuthResponse;
import com.abs.www.dto.auth.LoginRequest;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/public/auth")
public class AuthController {
	private final AuthService authService;
	public AuthController(AuthService authService) {
		this.authService=authService;
	}
	@PostMapping("/register")
	public ResponseEntity<String> registerUser(@Valid @RequestBody RegistrationRequest request) {
		authService.registerPatient(request);
		return new ResponseEntity<>("Patient registered successfully!",HttpStatus.CREATED);
	}
	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
		return ResponseEntity.ok(authService.login(request));
	}
}
