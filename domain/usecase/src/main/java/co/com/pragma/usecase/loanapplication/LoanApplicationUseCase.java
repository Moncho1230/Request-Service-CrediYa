package co.com.pragma.usecase.loanapplication;

import co.com.pragma.model.loanapplication.LoanApplication;
import co.com.pragma.model.loanapplication.gateways.LoanApplicationRepository;
import co.com.pragma.model.loantype.gateways.LoanTypeRepository;
import co.com.pragma.model.shared.gateway.TransactionalOperatorGateway;
import co.com.pragma.model.shared.exceptions.ValidationException;
import co.com.pragma.model.shared.exceptions.ErrorMessages;
import co.com.pragma.model.shared.exceptions.AmountValidator;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.regex.Pattern;

/**
 * Caso de uso para la creación de solicitudes de préstamo.
 */
@RequiredArgsConstructor
public class LoanApplicationUseCase {

    private final LoanApplicationRepository loanApplicationRepository;
    private final LoanTypeRepository loanTypeRepository;
    private final TransactionalOperatorGateway transactionalOperatorGateway;

    private static final String DEFAULT_STATE_ID = "1";
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    /**
     * Crea una nueva solicitud de préstamo de forma reactiva y transaccional.
     * @param loanApplication solicitud a crear
     * @return Mono con la solicitud creada
     */
    public Mono<LoanApplication> createLoanApplication(LoanApplication loanApplication) {
        return validate(loanApplication)
                .flatMap(validApplication ->
                        loanTypeRepository.findByName(validApplication.getName_loan_type())
                                .switchIfEmpty(Mono.error(new ValidationException(ErrorMessages.LOAN_TYPE_NOT_FOUND)))
                                .then(Mono.just(validApplication))
                )
                .map(validApplication -> validApplication.toBuilder()
                        .id_state(DEFAULT_STATE_ID)
                        .build())
                .flatMap(applicationToSave ->
                        transactionalOperatorGateway.executeTransactional(() ->
                                loanApplicationRepository.save(applicationToSave)
                        )
                );
    }

    /**
     * Valida los campos de la solicitud de préstamo.
     * @param loanApplication solicitud a validar
     * @return Mono con la solicitud válida o error si no cumple las reglas
     */
    private Mono<LoanApplication> validate(LoanApplication loanApplication) {
        return Mono.just(loanApplication)
                .filter(app -> app.getId_client() != null && !app.getId_client().isEmpty())
                .switchIfEmpty(Mono.error(new ValidationException(ErrorMessages.CLIENT_ID_REQUIRED)))
                .filter(app -> app.getAmount() != null && !app.getAmount().isEmpty())
                .switchIfEmpty(Mono.error(new ValidationException(ErrorMessages.AMOUNT_REQUIRED)))
                .filter(app -> AmountValidator.isValid(app.getAmount()))
                .switchIfEmpty(Mono.error(new ValidationException(ErrorMessages.AMOUNT_INVALID)))
                .filter(app -> app.getLoan_term() != null && !app.getLoan_term().isEmpty())
                .switchIfEmpty(Mono.error(new ValidationException(ErrorMessages.LOAN_TERM_REQUIRED)))
                .filter(app -> app.getEmail() != null && !app.getEmail().isEmpty())
                .switchIfEmpty(Mono.error(new ValidationException(ErrorMessages.EMAIL_REQUIRED)))
                .filter(app -> EMAIL_PATTERN.matcher(app.getEmail()).matches())
                .switchIfEmpty(Mono.error(new ValidationException(ErrorMessages.EMAIL_INVALID)))
                .filter(app -> app.getName_loan_type() != null && !app.getName_loan_type().isEmpty())
                .switchIfEmpty(Mono.error(new ValidationException(ErrorMessages.LOAN_TYPE_REQUIRED)));
    }
}
