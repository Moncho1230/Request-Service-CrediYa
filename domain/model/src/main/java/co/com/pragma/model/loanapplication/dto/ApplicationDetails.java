package co.com.pragma.model.loanapplication.dto;

import java.time.LocalDate;

public record ApplicationDetails(
        String email,
        Long amount,
        LocalDate loanTerm,
        String loanType,
        Integer interestRate,
        String state,
        Float applicationMonthlyPayment
) {
}
