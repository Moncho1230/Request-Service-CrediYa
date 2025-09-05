package co.com.pragma.r2dbc.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;
import java.math.BigDecimal;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table("loan_application")
public class LoanApplicationEntity {
    @Id
    private Integer id;

    @Column("id_client")
    private String idClient;

    @Column("amount")
    private BigDecimal amount;

    @Column("loan_term")
    private String loanTerm;

    @Column("email")
    private String email;

    @Column("id_state")
    private Integer idState;

    @Column("id_loan_type")
    private Integer idLoanType;

    @Column("name_loan_type")
    private String nameLoanType;
}
