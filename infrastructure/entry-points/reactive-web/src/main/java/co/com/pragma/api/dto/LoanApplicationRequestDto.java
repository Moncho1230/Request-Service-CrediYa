package co.com.pragma.api.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class LoanApplicationRequestDto {
    @NotBlank(message = "{loanapplication.idClient.required}")
    private String idClient;

    @NotNull(message = "{loanapplication.amount.required}")
    private BigDecimal amount;

    @NotBlank(message = "{loanapplication.loanTerm.required}")
    private String loanTerm;

    @NotBlank(message = "{loanapplication.email.required}")
    @Email(message = "{loanapplication.email.invalid}")
    private String email;

    @NotNull(message = "{loanapplication.loanType.required}")
    private Integer idLoanType;

    @NotBlank(message = "{loanapplication.loanType.required}")
    private String nameLoanType;
}