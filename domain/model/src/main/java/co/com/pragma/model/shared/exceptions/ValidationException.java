package co.com.pragma.model.shared.exceptions;

/**
 * Excepción para errores de validación en la capa de dominio.
 */
public class ValidationException extends RuntimeException {
    public ValidationException(String message) {
        super(message);
    }
}