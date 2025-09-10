package co.com.pragma.api.loanapplication.dto;

import java.util.UUID;

public record LoanApplicationResponseDto(
        Integer amount,
        String loanTerm,
        String document,
        String email,
        UUID idState,
        UUID idLoanType

) {
}