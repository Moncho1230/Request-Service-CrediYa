package co.com.pragma.r2dbc.loanapplication;

import co.com.pragma.model.dto.PaginationParams;
import co.com.pragma.model.dto.PaginationResponse;
import co.com.pragma.model.loanapplication.LoanApplication;
import co.com.pragma.model.loanapplication.dto.ApplicationDetails;
import co.com.pragma.model.loanapplication.dto.ApplicationFilter;
import co.com.pragma.model.loanapplication.gateways.LoanApplicationRepository;
import co.com.pragma.model.shared.exceptions.ResponseCode;
import co.com.pragma.model.state.States;
import co.com.pragma.r2dbc.loanapplication.entity.LoanApplicationEntity;
import co.com.pragma.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.reactive.TransactionalOperator;
import org.springframework.r2dbc.core.DatabaseClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Adapter reactivo para operaciones de persistencia de LoanApplication.
 */
@Repository
public class LoanApplicationReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        LoanApplication,
        LoanApplicationEntity,
        String,
        LoanApplicationReactiveRepository
> implements LoanApplicationRepository {
    public LoanApplicationReactiveRepositoryAdapter(LoanApplicationReactiveRepository repository, ObjectMapper mapper, TransactionalOperator transactionalOperator, DatabaseClient databaseClient) {
        super(repository, mapper, d -> mapper.map(d, LoanApplication.class));
        this.transactionalOperator = transactionalOperator;
        this.databaseClient = databaseClient;
    }
    private final TransactionalOperator transactionalOperator;
    private final DatabaseClient databaseClient;

    @Override
    public Mono<LoanApplication> save(LoanApplication entity){
        return transactionalOperator.transactional(
                super.save(entity)
        );
    }

    @Override
    public Mono<PaginationResponse<ApplicationDetails>> findByFilter(ApplicationFilter applicationFilter, PaginationParams paginationParams) {
        String baseQuery = """ 
                FROM loanapps s
                JOIN loan_types t ON s.id_loan_type = t.id
                JOIN states e ON e.id = s.id_state WHERE""" + addDynamicFilter(applicationFilter);

        String countQuery = "SELECT COUNT(*) AS total " + baseQuery;

        String dataQuery = """
                SELECT s.email,
                       s.mount,
                       s.loan_term,
                       t.name AS loan_type,
                       t.interest_rate,
                       e.name AS loan_state,
                       (t.interest_rate / 100) * s.mount AS monthly_amount
                """ + baseQuery + " LIMIT :limit OFFSET :offset";
        System.out.println(dataQuery);
        Mono<Long> totalValues = databaseClient.sql(countQuery)
                .map((row, meta) -> row.get("total", Long.class))
                .one();

        return totalValues.flatMap(total -> {
            int totalPages = (int) Math.ceil((double) total / paginationParams.limit());

            Flux<ApplicationDetails> dataFlux = Flux.range(0, totalPages)
                    .flatMapSequential(page -> {
                        int offset = page * paginationParams.limit();
                        return databaseClient.sql(dataQuery)
                                .bind("limit", paginationParams.limit())
                                .bind("offset", offset)
                                .map((row, meta) -> new ApplicationDetails(
                                        row.get("email", String.class),
                                        row.get("mount", Long.class),
                                        row.get("loan_term", LocalDate.class),
                                        row.get("loan_type", String.class),
                                        row.get("interest_rate", Integer.class),
                                        row.get("loan_state", String.class),
                                        row.get("monthly_amount", Float.class)
                                ))
                                .all();
                    });

            return dataFlux.collectList()
                    .map(allData -> new PaginationResponse<>(
                            ResponseCode.STATES_PAGINATED.getMessage(),
                            ResponseCode.STATES_PAGINATED.getBusinessCode(),
                            paginationParams.limit(),
                            total,
                            allData
                    ));
        });
    }

    private String addDynamicFilter(ApplicationFilter applicationFilter) {
        StringBuilder filter = new StringBuilder();

        String states = applicationFilter.states()
                .filter(list -> !list.isEmpty())
                .orElse(List.of(States.APROVED.getValue(), States.REJECTED.getValue()))
                .stream()
                .map(state -> String.format("'%s'", state))
                .collect(Collectors.joining(", "));

        filter.append(String.format(" e.name IN (%s)", states));

        filter.append(String.format(" OR t.auto_validation IS %s", applicationFilter.manualCheck().isPresent() ? "TRUE" : "FALSE"));
        return new String(filter);

    }

}
