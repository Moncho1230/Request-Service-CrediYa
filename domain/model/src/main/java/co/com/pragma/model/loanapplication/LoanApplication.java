package co.com.pragma.model.loanapplication;

import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * Modelo de dominio que representa una solicitud de préstamo.
 */
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class LoanApplication {
    private Integer id;
    private String idClient;
    private BigDecimal amount;
    private String loanTerm;
    private String email;
    private Integer idState;
    private Integer idLoanType;
    private String nameLoanType;
}
