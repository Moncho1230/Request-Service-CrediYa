package co.com.pragma.model.shared.exceptions;

/**
 * Utilidad para validar el campo de monto en una solicitud.
 */
public class AmountValidator {
    private AmountValidator() {}

    /**
     * Valida si el monto es un número válido y no negativo.
     * @param amount monto a validar
     * @return true si es válido, false en caso contrario
     */
    public static boolean isValid(String amount) {
        try {
            return Double.parseDouble(amount) >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}