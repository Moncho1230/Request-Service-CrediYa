package co.com.pragma.api.exceptions;

public class ValidationWebException extends RuntimeException {
    public ValidationWebException(String message) {
        super(message);
    }
}