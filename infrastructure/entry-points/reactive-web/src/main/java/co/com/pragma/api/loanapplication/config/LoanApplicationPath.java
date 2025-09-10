package co.com.pragma.api.loanapplication.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "routes.paths.applications")
public class LoanApplicationPath {
    private String applications;
}
