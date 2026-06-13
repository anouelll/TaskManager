package ej.spring.rev.otp.service;


public interface OtpService {

   void initiateOtpChallenge(String preAuthToken);
   boolean validateOtp(String preAuthToken, String otp);
   void deleteOtp(String preAuthToken);
}