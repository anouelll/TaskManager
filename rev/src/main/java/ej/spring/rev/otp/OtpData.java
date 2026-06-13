package ej.spring.rev.otp;

import lombok.Data;

@Data
public class OtpData {

    private String otpHash;
    private int attempts;
}
