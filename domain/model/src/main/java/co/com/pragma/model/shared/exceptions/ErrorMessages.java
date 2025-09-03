package co.com.pragma.model.shared.exceptions;

/**
 * Mensajes de error centralizados para validaciones de dominio.
 */
public class ErrorMessages {
    public static final String CLIENT_ID_REQUIRED = "El id del cliente es obligatorio";
    public static final String AMOUNT_REQUIRED = "El monto es obligatorio";
    public static final String LOAN_TERM_REQUIRED = "El plazo es obligatorio";
    public static final String EMAIL_REQUIRED = "El email es obligatorio";
    public static final String LOAN_TYPE_REQUIRED = "El tipo de préstamo es obligatorio";
    public static final String AMOUNT_INVALID = "El monto no es válido";
    public static final String EMAIL_INVALID = "El email no es válido";
    public static final String LOAN_TYPE_NOT_FOUND = "El tipo de préstamo especificado no existe";
}
