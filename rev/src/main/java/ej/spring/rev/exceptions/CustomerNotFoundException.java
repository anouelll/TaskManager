package ej.spring.rev.exceptions;



public class CustomerNotFoundException extends RuntimeException {

    private final String errorCode;
    public CustomerNotFoundException(String message) {
        super(message);
        this.errorCode = "CUSTOMER_NOT_FOUND";
    }
    public String getErrorCode() {
        return errorCode;
    }

}