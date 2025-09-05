package co.com.pragma.api;

import co.com.pragma.api.dto.LoanApplicationRequestDto;
import co.com.pragma.api.dto.LoanApplicationResponseDto;
import co.com.pragma.api.mapper.LoanApplicationDtoMapper;
import co.com.pragma.usecase.loanapplication.LoanApplicationUseCase;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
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
    void testCreateLoanApplicationSuccess() {
        // Arrange
        LoanApplicationRequestDto requestDto = new LoanApplicationRequestDto();
        requestDto.setIdClient("123");
        requestDto.setAmount(new BigDecimal("1000.00"));
        requestDto.setLoanTerm("12 meses");
        requestDto.setEmail("test@email.com");
        requestDto.setIdLoanType(1);
        requestDto.setNameLoanType("Hipotecario");

        when(validator.validate(any())).thenReturn(Collections.emptySet());
        when(mapper.toLoanApplication(any())).thenReturn(new co.com.pragma.model.loanapplication.LoanApplication());
        when(useCase.createLoanApplication(any())).thenReturn(Mono.just(new co.com.pragma.model.loanapplication.LoanApplication()));
        when(mapper.toResponse(any())).thenReturn(new LoanApplicationResponseDto());

        ServerRequest serverRequest = mock(ServerRequest.class);
        when(serverRequest.bodyToMono(LoanApplicationRequestDto.class)).thenReturn(Mono.just(requestDto));

        // Act & Assert
        Mono<ServerResponse> responseMono = handler.createLoanApplication(serverRequest);

        StepVerifier.create(responseMono)
                .expectNextMatches(response -> response.statusCode().is2xxSuccessful())
                .verifyComplete();

        verify(validator).validate(any());
        verify(mapper).toLoanApplication(any());
        verify(useCase).createLoanApplication(any());
        verify(mapper).toResponse(any());
    }
}