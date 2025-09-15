package co.com.pragma.usecase.loanapplication;

import co.com.pragma.model.auth.Role;
import co.com.pragma.model.dto.PaginationParams;
import co.com.pragma.model.dto.PaginationResponse;
import co.com.pragma.model.exception.BusinessException;
import co.com.pragma.model.loanapplication.LoanApplication;
import co.com.pragma.model.loanapplication.dto.ApplicationDetails;
import co.com.pragma.model.loanapplication.dto.ApplicationFilter;
import co.com.pragma.model.loanapplication.gateways.LoanApplicationRepository;
import co.com.pragma.model.loantype.gateways.LoanTypeRepository;
import co.com.pragma.model.shared.exceptions.BusinessErrorCode;
import co.com.pragma.model.shared.exceptions.DefaultProperties;
import co.com.pragma.model.shared.gateway.AuthGateway;
import co.com.pragma.model.shared.gateway.TransactionalOperatorGateway;
import co.com.pragma.model.shared.gateway.UserGateway;
import co.com.pragma.model.state.State;
import co.com.pragma.model.state.gateways.StateRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;


@RequiredArgsConstructor
public class    LoanApplicationUseCase {
    private final LoanApplicationRepository loanApplicationRepository;
    private final LoanTypeRepository loanTypeRepository;
    private final StateRepository stateRepository;
    private final UserGateway userGateway;
    private final AuthGateway authGateway;

    public Mono<LoanApplication> save(LoanApplication loanApplication, String typeLoanName, String userDocument, String userEmail, String authHeader) {
        final State initialState = new State().toBuilder().name(DefaultProperties.INITIAL_STATE_NAME.getProperty()).build();

        return
                authGateway.isEmailEqualToToken(userEmail, authHeader)
                        .filter(Boolean::booleanValue)
                        .switchIfEmpty(Mono.error(new BusinessException(BusinessErrorCode.UNAUTHORIZED_LOAN_CREATION)))
                        .flatMap(exists -> userGateway.existsByEmailAndDocument(userEmail, userDocument, authHeader))
                        .filter(Boolean::booleanValue)
                        .switchIfEmpty(Mono.error(new BusinessException(BusinessErrorCode.USER_NOT_FOUND)))
                        .flatMap(exists -> loanTypeRepository.findByName(typeLoanName))
                        .switchIfEmpty(Mono.error(new BusinessException(BusinessErrorCode.TYPE_LOAN_NOT_FOUND)))
                        .flatMap(typeLoan -> {
                            LoanApplication appWithLoanId = loanApplication.toBuilder().idLoanType(typeLoan.getId()).build();
                            return stateRepository.save(initialState).map(stateSaved ->
                                    appWithLoanId.toBuilder().idState(stateSaved.getId()).build());

                        })
                        .flatMap(loanApplicationRepository::save);

    }
    public Mono<PaginationResponse<ApplicationDetails>> findByFilter(ApplicationFilter applicationFilter, PaginationParams paginationParams, String authHeader){
        return authGateway.getRoleByAuthHeaderToken(authHeader)
                .filter(email -> !email.isEmpty() || !email.equals(Role.ADVISOR.getValue()))
                .flatMap(x -> loanApplicationRepository.findByFilter(applicationFilter, paginationParams))
                .switchIfEmpty(Mono.error(new BusinessException(BusinessErrorCode.UNAUTHORIZED_LOAN_CREATION)));
    }
}
