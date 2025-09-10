package co.com.pragma.model.shared.gateway;

import reactor.core.publisher.Mono;

public interface UserGateway {
    Mono<Boolean> existsByEmailAndDocument(String document, String email, String authHeader);
}