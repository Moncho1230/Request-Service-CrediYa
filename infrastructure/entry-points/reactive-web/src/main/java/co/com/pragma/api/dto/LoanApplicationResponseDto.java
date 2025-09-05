package co.com.pragma.api.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class LoanApplicationResponseDto {
    private Integer id;
    private String idClient;
    private BigDecimal amount;
    private String loanTerm;
    private String email;
    private Integer idState;
    private Integer idLoanType;
    private String nameLoanType;
}