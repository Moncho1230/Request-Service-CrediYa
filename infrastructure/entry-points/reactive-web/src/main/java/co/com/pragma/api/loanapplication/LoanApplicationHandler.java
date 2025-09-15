package co.com.pragma.api.loanapplication;

import co.com.pragma.api.helper.RequestValidator;
import co.com.pragma.api.loanapplication.dto.CreateLoanApplicationDto;
import co.com.pragma.api.loanapplication.mapper.LoanApplicationDtoMapper;
import co.com.pragma.model.dto.PaginationParams;
import co.com.pragma.model.dto.PaginationResponse;
import co.com.pragma.model.loanapplication.dto.ApplicationFilter;
import co.com.pragma.usecase.loanapplication.LoanApplicationUseCase;
import io.swagger.v3.oas.models.headers.Header;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import co.com.pragma.api.helper.ResponseMapper;
import co.com.pragma.model.shared.exceptions.ResponseCode;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class LoanApplicationHandler {
    private final LoanApplicationUseCase loanApplicationUseCase;
    private final RequestValidator requestValidator;
    private final LoanApplicationDtoMapper loanApplicationDtoMapper;

    public Mono<ServerResponse> createLoanApplication(ServerRequest serverRequest) {
        String authHeader = serverRequest.headers().firstHeader(HttpHeaders.AUTHORIZATION);
        return serverRequest.bodyToMono(CreateLoanApplicationDto.class)
                .flatMap(requestValidator::validator)
                .flatMap(createLoanApplicationDto ->
                        loanApplicationUseCase.save(
                                        loanApplicationDtoMapper.toApplication(createLoanApplicationDto),
                                        createLoanApplicationDto.loanTypeName(),
                                        createLoanApplicationDto.document(),
                                        createLoanApplicationDto.email(),
                                        authHeader)
                                .map(loanApplicationDtoMapper::toResponseData))
                .map(data -> ResponseMapper.mapBodyResponse(ResponseCode.APPLICATION_CREATED, data))
                .flatMap(responseDto -> ServerResponse.status(HttpStatus.CREATED).bodyValue(responseDto));
    }
    public Mono<ServerResponse> findByFilter(ServerRequest serverRequest) {
        String authHeader = serverRequest.headers().firstHeader(HttpHeaders.AUTHORIZATION);
        int limit = serverRequest.queryParam("limit").isPresent() ? Integer.parseInt(serverRequest.queryParam("limit").get()) : 10;
        int page = serverRequest.queryParam("page").isPresent()? Integer.parseInt(serverRequest.queryParam("page").get()) : 1;
        Optional<List<String>> states = serverRequest.queryParam("states").map(s -> Arrays.asList(s.split(",")));
        Optional<Boolean> manualCheck = serverRequest.queryParam("manualCheck").map(Boolean::parseBoolean);
        return ServerResponse.ok().body(loanApplicationUseCase.findByFilter(new ApplicationFilter(states,manualCheck), new PaginationParams(limit, page), authHeader), PaginationResponse.class);

    }
}
