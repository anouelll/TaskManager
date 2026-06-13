package ej.spring.rev.auth.service;

import java.util.List;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import ej.spring.rev.auth.dto.AuthResponse;
import ej.spring.rev.auth.dto.LoginRequestDTO;
import ej.spring.rev.auth.dto.LoginResponseDTO;
import ej.spring.rev.auth.dto.RegisterRequestDTO;
import ej.spring.rev.auth.dto.VerifyOtpRequest;
import ej.spring.rev.auth.model.PreAuthData;
import ej.spring.rev.entities.Customer;
import ej.spring.rev.otp.service.OtpService;
import ej.spring.rev.repositories.CustomerRepository;
import ej.spring.rev.security.jwt.JwtService;
import ej.spring.rev.security.model.CustomUserDetails;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final CustomerRepository customerRepository;
    private final PreAuthService preAuthService;
    private final OtpService otpService;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            AuthenticationManager authenticationManager,
            CustomerRepository customerRepository,
            PreAuthService preAuthService,
            OtpService otpService,
            JwtService jwtService,
            PasswordEncoder passwordEncoder
    ) {
        this.authenticationManager = authenticationManager;
        this.customerRepository = customerRepository;
        this.preAuthService = preAuthService;
        this.otpService = otpService;
        this.jwtService = jwtService;
		this.passwordEncoder = passwordEncoder;
    }

    public LoginResponseDTO login(LoginRequestDTO loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.email(),
                        loginRequest.password()
                )
        );

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        String preAuthToken = preAuthService.createPreAuth(userDetails.getId());
        otpService.initiateOtpChallenge(preAuthToken);

        return new LoginResponseDTO(preAuthToken);
    }

    public AuthResponse verifyOtp(VerifyOtpRequest request) {
        PreAuthData preAuthData = preAuthService.getPreAuthData(request.preAuthToken());
        if (preAuthData == null) {
            throw new BadCredentialsException("Invalid or expired pre-auth token");
        }

        boolean valid = otpService.validateOtp(request.preAuthToken(), request.otp());
        if (!valid) {
            preAuthService.incrementAttempts(request.preAuthToken());
            throw new BadCredentialsException("Invalid OTP");
        }

        Customer customer = customerRepository.findById(preAuthData.getCustomerId())
                .orElseThrow(() -> new UsernameNotFoundException("Customer not found"));

        CustomUserDetails userDetails = new CustomUserDetails(
                customer.getId(),
                customer.getEmail(),
                customer.getPassword(),
                List.of(new SimpleGrantedAuthority(customer.getRole().name()))
        );

        String jwt = jwtService.generateToken(userDetails);
        return new AuthResponse(jwt);
    }

    public void register(RegisterRequestDTO registerRequestDTO){
        if(customerRepository.findByEmail(registerRequestDTO.email()) != null) {
            throw new IllegalArgumentException("Email already in use");
        }

        Customer customer = new Customer();
        customer.setName(registerRequestDTO.name());
        customer.setEmail(registerRequestDTO.email());
        customer.setPassword(passwordEncoder.encode(registerRequestDTO.password()));
        customer.setRole(registerRequestDTO.role());
        customerRepository.save(customer);
    }

    
}