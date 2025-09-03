package co.com.pragma.api.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class LoanApplicationRequestDto {
    @NotBlank(message = "{loanapplication.idClient.required}")
    private String idClient;

    @NotBlank(message = "{loanapplication.amount.required}")
    private String amount;

    @NotBlank(message = "{loanapplication.loanTerm.required}")
    private String loanTerm;

    @NotBlank(message = "{loanapplication.email.required}")
    @Email(message = "{loanapplication.email.invalid}")
    private String email;

    @NotBlank(message = "{loanapplication.idClient.required}")
    private String idLoanType;

    @NotBlank(message = "{loanapplication.loanType.required}")
    private String nameLoanType;
}