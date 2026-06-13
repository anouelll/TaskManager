package ej.spring.rev.exceptions;

public class TaskNotFoundException extends RuntimeException {

    private final String errorCode;
    public TaskNotFoundException(String message) {
        super(message);
        this.errorCode = "TASK_NOT_FOUND";
    }
    public String getErrorCode() {
        return errorCode;
    }

}
