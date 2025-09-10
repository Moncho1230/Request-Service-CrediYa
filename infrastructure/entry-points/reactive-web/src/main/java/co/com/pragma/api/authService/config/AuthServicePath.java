package co.com.pragma.api.authService.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "routes.paths.auth-microservice")
public class AuthServicePath {
    private String baseUrl;
}