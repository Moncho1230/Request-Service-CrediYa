package co.com.pragma.r2dbc;

import co.com.pragma.model.shared.gateway.TransactionalOperatorGateway;
import org.springframework.stereotype.Component;
import org.springframework.transaction.ReactiveTransactionManager;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Mono;

import java.util.function.Supplier;

/**
 * Implementación de TransactionalOperatorGateway usando Spring TransactionalOperator.
 */
@Component
public class TransactionalOperatorGatewayImpl implements TransactionalOperatorGateway {

    private final TransactionalOperator transactionalOperator;

    public TransactionalOperatorGatewayImpl(ReactiveTransactionManager transactionManager) {
        this.transactionalOperator = TransactionalOperator.create(transactionManager);
    }

    @Override
    public <T> Mono<T> executeTransactional(Supplier<Mono<T>> action) {
        return transactionalOperator.transactional(Mono.defer(action));
    }
}