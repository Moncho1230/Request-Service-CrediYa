package co.com.pragma.api.authService.auth;

import co.com.pragma.api.authService.auth.config.AuthPath;
import co.com.pragma.api.authService.auth.dto.EmailEqualToTokenDto;
import co.com.pragma.model.exception.BusinessException;
import co.com.pragma.model.shared.gateway.AuthGateway;
import co.com.pragma.model.dto.ResponseDto;


import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class AuthGatewayAdapter implements AuthGateway {

    private final AuthPath authPath;
    private final WebClient webClient;

    @Override
    public Mono<Boolean> isEmailEqualToToken(String email, String authHeader) {

        return webClient.post()
                .uri(authPath.getIsEmailEqualToToken())
                .header("Authorization", authHeader)
                .bodyValue(new EmailEqualToTokenDto(email))
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<ResponseDto<Boolean>>() {
                })
                .flatMap(response -> Mono.just(response.data()));
    }
    @Override
    public Mono<String> getRoleByAuthHeaderToken(String authHeader) {
        return webClient.get()
                .uri(authPath.getGetRoleByAuthHeaderToken())
                .header(HttpHeaders.AUTHORIZATION, authHeader)
                .retrieve()
                .onStatus(
                        status -> !status.is2xxSuccessful(),
                        response -> response.bodyToMono(Map.class)
                                .flatMap(body -> {
                                    String message = (String) body.get("message");
                                    String code = (String) body.get("code");
                                    return Mono.error(new BusinessException(message, code));
                                })
                )
                .bodyToMono(new ParameterizedTypeReference<ResponseDto<String>>() {
                })
                .flatMap(response -> Mono.just(response.data()));

    }
}