package co.com.pragma.usecase.loanapplication;

import co.com.pragma.model.loanapplication.LoanApplication;
import co.com.pragma.model.loanapplication.gateways.LoanApplicationRepository;
import co.com.pragma.model.loantype.LoanType;
import co.com.pragma.model.loantype.gateways.LoanTypeRepository;
import co.com.pragma.model.shared.gateway.TransactionalOperatorGateway;
import co.com.pragma.model.shared.exceptions.ValidationException;
import co.com.pragma.model.shared.exceptions.NotFoundException;
import co.com.pragma.model.shared.exceptions.ErrorMessages;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class LoanApplicationUseCaseTest {

    private LoanApplicationRepository loanApplicationRepository;
    private LoanTypeRepository loanTypeRepository;
    private TransactionalOperatorGateway transactionalOperatorGateway;
    private LoanApplicationUseCase useCase;

    @BeforeEach
    void setUp() {
        loanApplicationRepository = mock(LoanApplicationRepository.class);
        loanTypeRepository = mock(LoanTypeRepository.class);
        transactionalOperatorGateway = mock(TransactionalOperatorGateway.class);
        useCase = new LoanApplicationUseCase(loanApplicationRepository, loanTypeRepository, transactionalOperatorGateway);
    }

    @Test
    void testCreateLoanApplicationSuccess() {
        LoanApplication app = LoanApplication.builder()
                .idClient("123")
                .amount(new BigDecimal("1000.00"))
                .loanTerm("12 meses")
                .email("test@email.com")
                .nameLoanType("Hipotecario")
                .build();

        when(loanTypeRepository.findByName("Hipotecario")).thenReturn(Mono.just(new LoanType()));
        when(transactionalOperatorGateway.executeTransactional(any()))
    .thenAnswer(invocation -> {
        // Obtén el supplier y ejecútalo
        java.util.function.Supplier<?> supplier = invocation.getArgument(0);
        return supplier.get();
    });
        when(loanApplicationRepository.save(any())).thenReturn(Mono.just(app.toBuilder().id(1).build()));

        StepVerifier.create(useCase.createLoanApplication(app))
                .expectNextMatches(result -> result.getIdClient().equals("123") && result.getId() == 1)
                .verifyComplete();

        verify(loanTypeRepository).findByName("Hipotecario");
        verify(loanApplicationRepository).save(any());
    }

    @Test
    void testCreateLoanApplicationLoanTypeNotFound() {
        LoanApplication app = LoanApplication.builder()
                .idClient("123")
                .amount(new BigDecimal("1000.00"))
                .loanTerm("12 meses")
                .email("test@email.com")
                .nameLoanType("NoExiste")
                .build();

        when(loanTypeRepository.findByName("NoExiste")).thenReturn(Mono.empty());

        StepVerifier.create(useCase.createLoanApplication(app))
                .expectErrorMatches(e -> e instanceof NotFoundException &&
                        e.getMessage().equals(ErrorMessages.LOAN_TYPE_NOT_FOUND))
                .verify();

        verify(loanTypeRepository).findByName("NoExiste");
        verify(loanApplicationRepository, never()).save(any());
    }

    @Test
    void testCreateLoanApplicationValidationError() {
        LoanApplication app = LoanApplication.builder()
                .idClient("") // vacío
                .amount(new BigDecimal("1000.00"))
                .loanTerm("12 meses")
                .email("test@email.com")
                .nameLoanType("Hipotecario")
                .build();

        StepVerifier.create(useCase.createLoanApplication(app))
                .expectErrorMatches(e -> e instanceof ValidationException &&
                        e.getMessage().equals(ErrorMessages.CLIENT_ID_REQUIRED))
                .verify();

        verify(loanTypeRepository, never()).findByName(any());
        verify(loanApplicationRepository, never()).save(any());
    }
}