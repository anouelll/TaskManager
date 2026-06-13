package ej.spring.rev.otp.service;

import java.security.SecureRandom;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import ej.spring.rev.auth.model.PreAuthData;
import ej.spring.rev.auth.service.PreAuthService;
import ej.spring.rev.otp.OtpData;
import ej.spring.rev.redis.RedisService;

@Service
public class OtpServiceImpl implements OtpService {


    private static final int OTP_TTL_SECONDS = 60; // 1 minute TTL for OTP
    private static final int MAX_OTP_ATTEMPTS = 3;
    private final PreAuthService preAuthService;
    private final RedisService redisService;
    private final PasswordEncoder passwordEncoder;
    private final SecureRandom secureRandom = new SecureRandom();

    public OtpServiceImpl(PreAuthService preAuthService, RedisService redisService, PasswordEncoder passwordEncoder) {
        this.preAuthService = preAuthService;
        this.redisService = redisService;
        this.passwordEncoder = passwordEncoder;
    }

    private String otpKey(String preAuthToken) {
        return "otp:" + preAuthToken;
    }



    @Override
    public void initiateOtpChallenge(String preAuthToken) {


        PreAuthData data = preAuthService.getPreAuthData(preAuthToken);
        if(data == null) {
            throw new IllegalArgumentException("Invalid pre-auth token");
        }

        String otp = generateOtp();
        String hash = hashOtp(otp);
        
        OtpData otpData = new OtpData();
        otpData.setOtpHash(hash);
        otpData.setAttempts(0);
        redisService.set(otpKey(preAuthToken), otpData, OTP_TTL_SECONDS);

    }


    @Override
    public boolean validateOtp(String preAuthToken, String otp) {
        
        OtpData otpData = (OtpData) redisService.get(otpKey(preAuthToken));
        if(otpData == null){
            return false; // OTP expired or not initiated
        }

        if(otpData.getAttempts() >= MAX_OTP_ATTEMPTS){
            redisService.delete(otpKey(preAuthToken));
            preAuthService.deletePreAuth(preAuthToken);
            return false; // Too many attempts
        }

        boolean match = passwordEncoder.matches(otp, otpData.getOtpHash());
        if(!match){
            otpData.setAttempts(otpData.getAttempts() + 1);
            redisService.set(otpKey(preAuthToken), otpData, OTP_TTL_SECONDS); // Update attempts
            return false; // Invalid OTP
        }
        redisService.delete(otpKey(preAuthToken)); // OTP validated, remove from Redis
        preAuthService.deletePreAuth(preAuthToken); // Clean up pre-auth data
        return true; // OTP valid

    }
    private String generateOtp() {
        int number = secureRandom.nextInt(900000) + 100000; // Generate a 6-digit OTP
        return String.valueOf(number);
    }
    private String hashOtp(String otp) {
        return passwordEncoder.encode(otp);
    }



    @Override
    public void deleteOtp(String preAuthToken) {
        redisService.delete(otpKey(preAuthToken));
    }
}
