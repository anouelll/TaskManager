package ej.spring.rev.exceptions;


import java.time.Instant;

import org.jboss.logging.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // @ExceptionHandler(Exception.class)
    // public ResponseEntity<T> handleGenericException(Exception ex) {
    //     ErrorResponse errorResponse = new ErrorResponse(
    //        ex.getMessage(),
    //         (String) MDC.get("traceId")
    //     );
    //     return ResponseEntity.status(500).body(errorResponse);
    // }

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleCustomerNotFoundException(CustomerNotFoundException ex) {
        ErrorResponse errorResponse = new ErrorResponse(
            ex.getMessage(),
            ex.getErrorCode(),
            404,
            Instant.now(),
            (String) MDC.get("traceId")
        );
        return ResponseEntity.status(404).body(errorResponse);
    }

    @ExceptionHandler(TaskNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleTaskNotFoundException(TaskNotFoundException ex)
    {
        ErrorResponse errorResponse = new ErrorResponse(
            ex.getMessage(),
            ex.getErrorCode(),
            HttpStatus.NOT_FOUND.value(),
            Instant.now(),
            (String) MDC.get("traceId")
        );
        return ResponseEntity.status(404).body(errorResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        ErrorResponse errorResponse = new ErrorResponse(
            "Invalid input data",
            "INVALID_INPUT",
            400,
            Instant.now(),
            (String) MDC.get("traceId")
        );
        return ResponseEntity.status(400).body(errorResponse);
    }

    @ExceptionHandler({ BadCredentialsException.class, UsernameNotFoundException.class })
    public ResponseEntity<ErrorResponse> handleAuthenticationException(RuntimeException ex) {
        ErrorResponse errorResponse = new ErrorResponse(
            ex.getMessage(),
            "AUTHENTICATION_FAILED",
            401,
            Instant.now(),
            (String) MDC.get("traceId")
        );
        return ResponseEntity.status(401).body(errorResponse);
    }

}
