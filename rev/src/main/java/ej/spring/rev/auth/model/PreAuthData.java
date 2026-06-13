package ej.spring.rev.auth.model;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class PreAuthData {

    private Long customerId;
    private int attempts;
    private LocalDateTime createdAt;
}
