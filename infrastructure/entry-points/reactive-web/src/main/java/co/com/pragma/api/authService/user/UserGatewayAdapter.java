package co.com.pragma.api.authService.user;

import co.com.pragma.api.authService.user.config.UserPath;
import co.com.pragma.api.authService.user.dto.ExistsByDocumentAndEmailDto;
import co.com.pragma.model.dto.ResponseDto;
import co.com.pragma.model.shared.gateway.UserGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class UserGatewayAdapter implements UserGateway {

    private final UserPath userPath;
    private final WebClient webClient;

    @Override
    public Mono<Boolean> existsByEmailAndDocument(String document, String email , String authHeader) {
        return webClient.post()
                .uri(userPath.getExistsByDocumentAndEmail())
                .header("Authorization", authHeader)
                .bodyValue(new ExistsByDocumentAndEmailDto(document, email))
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<ResponseDto<Boolean>>() {
                })
                .flatMap(response -> Mono.just(response.data()));
    }

}