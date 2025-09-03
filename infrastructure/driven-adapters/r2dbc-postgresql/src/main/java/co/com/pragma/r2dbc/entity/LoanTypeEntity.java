package co.com.pragma.r2dbc.entity;

import lombok.Setter;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table("loan_type")
public class LoanTypeEntity {
    @Id
    private String id;
    private String name;
    private Integer min_amount;
    private Integer max_amount;
    private Float interest_rate;
    private Boolean auto_validation;

}