package co.com.pragma.r2dbc;

import co.com.pragma.r2dbc.entity.LoanTypeEntity;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

/**
 * Repositorio reactivo para operaciones CRUD sobre LoanTypeEntity.
 */
public interface LoanTypeReactiveRepository extends ReactiveCrudRepository<LoanTypeEntity, String>,
        ReactiveQueryByExampleExecutor<LoanTypeEntity> {

    /**
     * Busca un tipo de préstamo por nombre.
     * @param name nombre del tipo de préstamo
     * @return Mono con el tipo de préstamo si existe, vacío si no
     */
    Mono<LoanTypeEntity> findByName(String name);
}
