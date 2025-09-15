package co.com.pragma.model.user;

import reactor.core.publisher.Mono;

public interface UserGateway {
    Mono<Boolean> existsByDocumentAndEmail(String document, String email, String authHeader);
}
