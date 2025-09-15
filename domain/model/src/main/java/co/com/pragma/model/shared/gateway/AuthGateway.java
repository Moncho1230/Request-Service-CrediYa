package co.com.pragma.model.shared.gateway;

import reactor.core.publisher.Mono;

public interface AuthGateway {
    Mono<Boolean> isEmailEqualToToken(String email, String token);
    Mono<String> getRoleByAuthHeaderToken(String authHeader);
}
