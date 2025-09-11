package co.com.pragma.api.loanapplication.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Getter
@Setter
@ConfigurationProperties(prefix = "routes.loans")
@Validated
public class LoanApplicationPath {
    private String loans;
}
