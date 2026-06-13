package ej.spring.rev.auth.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ej.spring.rev.auth.dto.AuthResponse;
import ej.spring.rev.auth.dto.LoginRequestDTO;
import ej.spring.rev.auth.dto.LoginResponseDTO;
import ej.spring.rev.auth.dto.RegisterRequestDTO;
import ej.spring.rev.auth.dto.VerifyOtpRequest;
import ej.spring.rev.auth.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

@PostMapping("/login")
public LoginResponseDTO login(@RequestBody LoginRequestDTO loginRequestDTO) {
    return authService.login(loginRequestDTO);
}

@PostMapping("/verify-otp")
public AuthResponse verifyOtp(@RequestBody VerifyOtpRequest verifyOtpRequest) {
    return authService.verifyOtp(verifyOtpRequest);
}

@PostMapping("/register")
public ResponseEntity<String> register(@RequestBody RegisterRequestDTO registerRequestDTO) {
    authService.register(registerRequestDTO);
    return ResponseEntity.ok("Registration successful");}
    
}