package co.com.pragma.model.shared.gateway;

import reactor.core.publisher.Mono;
import java.util.function.Supplier;

public interface TransactionalOperatorGateway {
    <T> Mono<T> executeTransactional(Supplier<Mono<T>> action);
}