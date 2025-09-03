package co.com.pragma.api.dto;

import lombok.Data;

@Data
public class LoanApplicationResponseDto {
    private String id;
    private String idClient;
    private String amount;
    private String loanTerm;
    private String email;
    private String idState;
    private String nameLoanType;
}