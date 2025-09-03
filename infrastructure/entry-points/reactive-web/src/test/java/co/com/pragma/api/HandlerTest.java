package co.com.pragma.api;

import co.com.pragma.api.dto.LoanApplicationRequestDto;
import co.com.pragma.api.dto.LoanApplicationResponseDto;
import co.com.pragma.api.mapper.LoanApplicationDtoMapper;
import co.com.pragma.model.loanapplication.LoanApplication;
import co.com.pragma.usecase.loanapplication.LoanApplicationUseCase;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class HandlerTest {

    private LoanApplicationUseCase useCase;
    private LoanApplicationDtoMapper mapper;
    private Validator validator;
    private Handler handler;

    @BeforeEach
    void setUp() {
        useCase = mock(LoanApplicationUseCase.class);
        mapper = mock(LoanApplicationDtoMapper.class);
        validator = mock(Validator.class);
        handler = new Handler(useCase, mapper, validator);
    }

    @Test
    void createLoanApplication_success() {
        LoanApplicationRequestDto dto = new LoanApplicationRequestDto();
        LoanApplication domain = new LoanApplication();
        LoanApplicationResponseDto responseDto = new LoanApplicationResponseDto();

        when(validator.validate(dto)).thenReturn(Collections.emptySet());
        when(mapper.toLoanApplication(dto)).thenReturn(domain);
        when(useCase.createLoanApplication(domain)).thenReturn(Mono.just(domain));
        when(mapper.toResponse(domain)).thenReturn(responseDto);

        ServerRequest request = mock(ServerRequest.class);
        when(request.bodyToMono(LoanApplicationRequestDto.class)).thenReturn(Mono.just(dto));

        Mono<ServerResponse> response = handler.createLoanApplication(request);

        StepVerifier.create(response)
                .expectNextMatches(serverResponse -> serverResponse.statusCode().is2xxSuccessful())
                .verifyComplete();
    }
}
