package co.com.pragma.model.loanapplication;

import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Modelo de dominio que representa una solicitud de préstamo.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class LoanApplication {
    private String id;
    private String id_client;
    private String amount;
    private String loan_term;
    private String email;
    private String id_state;
    private String id_loan_type;
    private String name_loan_type;
}
