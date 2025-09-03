package co.com.pragma.api.exceptions;

/**
 * Excepción para errores de validación en la capa de entry-points web.
 */
public class ValidationWebException extends RuntimeException {
    public ValidationWebException(String message) {
        super(message);
    }
}