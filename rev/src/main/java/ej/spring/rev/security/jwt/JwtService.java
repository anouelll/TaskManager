package ej.spring.rev.security.jwt;

import java.time.Instant;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import ej.spring.rev.security.model.CustomUserDetails;

@Service
public class JwtService {

    private final JwtEncoder jwtEncoder;

    public JwtService(JwtEncoder jwtEncoder) {
        this.jwtEncoder = jwtEncoder;
    }

    @Value("${jwt.expiration}")
    private long expiration;

    public String generateToken(CustomUserDetails userDetails) {
       Instant now = Instant.now();
       JwtClaimsSet claims = JwtClaimsSet.builder()
       .subject(userDetails.getEmail())
       .issuedAt(now)
       .expiresAt(now.plusSeconds(expiration))
       .claim("customerId", userDetails.getId())
       .claim("roles",userDetails.getAuthorities().stream().map(auth -> auth.getAuthority()).collect(Collectors.toList()))
       .build();
       return jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
    }
}
