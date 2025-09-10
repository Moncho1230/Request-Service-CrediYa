package co.com.pragma.api.authService.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
@RequiredArgsConstructor
public class WebClientConfig {
    private final AuthServicePath authMicroServicePath;

    @Bean
    public WebClient webClient() {
        return WebClient.builder()
                .baseUrl(authMicroServicePath.getBaseUrl())
                .build();
    }
}