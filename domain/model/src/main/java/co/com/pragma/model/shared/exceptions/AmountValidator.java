package co.com.pragma.model.shared.exceptions;

public class AmountValidator {
    private AmountValidator() {}

    public static boolean isValid(String amount) {
        try {
            return Double.parseDouble(amount) >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}