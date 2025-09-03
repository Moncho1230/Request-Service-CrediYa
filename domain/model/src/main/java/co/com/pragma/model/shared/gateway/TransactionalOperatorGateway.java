package co.com.pragma.model.shared.gateway;

import reactor.core.publisher.Mono;
import java.util.function.Supplier;

/**
 * Gateway para ejecutar operaciones de forma transaccional y reactiva.
 */
public interface TransactionalOperatorGateway {
    /**
     * Ejecuta una acción de forma transaccional.
     * @param action acción a ejecutar
     * @return resultado de la acción en un Mono
     */
    <T> Mono<T> executeTransactional(Supplier<Mono<T>> action);
}