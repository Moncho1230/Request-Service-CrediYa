package co.com.pragma.api;

import co.com.pragma.api.dto.LoanApplicationRequestDto;
import co.com.pragma.api.dto.LoanApplicationResponseDto;
import co.com.pragma.api.exceptions.ValidationWebException;
import co.com.pragma.api.mapper.LoanApplicationDtoMapper;
import co.com.pragma.usecase.loanapplication.LoanApplicationUseCase;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.util.Set;

/**
 * Handler reactivo para operaciones sobre solicitudes de préstamo.
 */
@Component
@RequiredArgsConstructor
public class Handler {
    private final LoanApplicationUseCase useCase;
    private final LoanApplicationDtoMapper mapper;
    private final Validator validator;

    /**
     * Endpoint reactivo para crear una solicitud de préstamo.
     * @param serverRequest petición HTTP
     * @return respuesta HTTP con la solicitud creada o error de validación
     */
    public Mono<ServerResponse> createLoanApplication(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(LoanApplicationRequestDto.class)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("loanapplication.not_found")))
                .flatMap(this::validate)
                .map(mapper::toLoanApplication)
                .flatMap(useCase::createLoanApplication)
                .map(mapper::toResponse)
                .flatMap(dto -> ServerResponse.created(URI.create("/api/v1/loan_app"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(dto));
    }

    /**
     * Valida el DTO de entrada usando Jakarta Validator.
     * @param dto DTO a validar
     * @return Mono con el DTO válido o error si hay violaciones
     */
    private Mono<LoanApplicationRequestDto> validate(LoanApplicationRequestDto dto) {
        return Mono.fromSupplier(() -> validator.validate(dto))
                .filter(Set::isEmpty)
                .map(empty -> dto)
                .switchIfEmpty(Mono.defer(() -> {
                    Set<ConstraintViolation<LoanApplicationRequestDto>> violations = validator.validate(dto);
                    String message = violations.iterator().next().getMessage();
                    return Mono.error(new ValidationWebException(message));
                }));
    }
}
