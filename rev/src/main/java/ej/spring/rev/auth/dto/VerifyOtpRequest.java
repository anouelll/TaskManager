package ej.spring.rev.auth.dto;

public record VerifyOtpRequest(
    String preAuthToken,
    String otp
) {

}
