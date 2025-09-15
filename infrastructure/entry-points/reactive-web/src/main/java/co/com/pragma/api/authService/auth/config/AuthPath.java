package co.com.pragma.api.authService.auth.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "routes.paths.auth-microservice.auth")
public class AuthPath {
    private String isEmailEqualToToken;
    private String getRoleByAuthHeaderToken;
}