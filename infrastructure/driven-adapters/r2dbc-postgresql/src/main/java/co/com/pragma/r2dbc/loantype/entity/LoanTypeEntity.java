package co.com.pragma.r2dbc.loantype.entity;

import lombok.Setter;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table("loan_types")
public class LoanTypeEntity {
    @Id
    @Column("id")
    private UUID id;
    @Column("name")
    private String name;
    @Column("min_amount")
    private Integer minAmount;
    @Column("max_amount")
    private Integer maxAmount;
    @Column("interest_rate")
    private Double interestRate;
    @Column("auto_validation")
    private Boolean autoValidation;

}