package ej.spring.rev.exceptions;

import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorResponse {

    private String message;
    private String errorCode;
    private int status;
    private Instant timestamp;
    private String traceId;
}
