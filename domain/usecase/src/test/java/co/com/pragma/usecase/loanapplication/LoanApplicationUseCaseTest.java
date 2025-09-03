package co.com.pragma.usecase.loanapplication;

import co.com.pragma.model.loanapplication.LoanApplication;
import co.com.pragma.model.loanapplication.gateways.LoanApplicationRepository;
import co.com.pragma.model.loantype.LoanType;
import co.com.pragma.model.loantype.gateways.LoanTypeRepository;
import co.com.pragma.model.shared.gateway.TransactionalOperatorGateway;
import co.com.pragma.model.shared.exceptions.ValidationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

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
    void createLoanApplication_success() {
        LoanApplication input = LoanApplication.builder()
                .id_client("123")
                .amount("1000")
                .loan_term("12")
                .email("test@mail.com")
                .name_loan_type("Personal")
                .build();

        when(loanTypeRepository.findByName("Personal")).thenReturn(Mono.just(new LoanType()));
        when(transactionalOperatorGateway.executeTransactional(any()))
                .thenAnswer(invocation -> ((Mono<LoanApplication>) ((java.util.function.Supplier<?>) invocation.getArgument(0)).get()));
        when(loanApplicationRepository.save(any())).thenReturn(Mono.just(input));

        StepVerifier.create(useCase.createLoanApplication(input))
                .expectNextMatches(app -> app.getId_client().equals("123"))
                .verifyComplete();
    }

    @Test
    void createLoanApplication_invalidAmount() {
        LoanApplication input = LoanApplication.builder()
                .id_client("123")
                .amount("-100")
                .loan_term("12")
                .email("test@mail.com")
                .name_loan_type("Personal")
                .build();

        StepVerifier.create(useCase.createLoanApplication(input))
                .expectError(ValidationException.class)
                .verify();
    }

    @Test
    void createLoanApplication_loanTypeNotFound() {
        LoanApplication input = LoanApplication.builder()
                .id_client("123")
                .amount("1000")
                .loan_term("12")
                .email("test@mail.com")
                .name_loan_type("Inexistente")
                .build();

        when(loanTypeRepository.findByName("Inexistente")).thenReturn(Mono.empty());

        StepVerifier.create(useCase.createLoanApplication(input))
                .expectError(ValidationException.class)
                .verify();
    }
}
