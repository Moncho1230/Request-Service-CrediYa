package co.com.pragma.r2dbc.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table("loan_application")
public class LoanApplicationEntity {
    @Id
    private String id;
    private String idClient;
    private String amount;
    private String loanTerm;
    private String email;
    private String idState;
    private String idLoanType;
    private String nameLoanType;
}
