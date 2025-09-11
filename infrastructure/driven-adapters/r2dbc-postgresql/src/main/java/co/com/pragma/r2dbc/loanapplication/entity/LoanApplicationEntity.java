package co.com.pragma.r2dbc.loanapplication.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table("loanapps")
public class LoanApplicationEntity {
    @Id
    @Column("id")
    private UUID id;

    @Column("document")
    private String document;

    @Column("amount")
    private Integer amount;

    @Column("loan_term")
    private LocalDate loanTerm;

    @Column("email")
    private String email;

    @Column("id_state")
    private UUID idState;

    @Column("id_loan_type")
    private UUID idLoanType;

}
