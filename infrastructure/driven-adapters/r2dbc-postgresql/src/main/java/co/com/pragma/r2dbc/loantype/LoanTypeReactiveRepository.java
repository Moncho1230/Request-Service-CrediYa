package co.com.pragma.r2dbc.loantype;

import co.com.pragma.model.loantype.LoanType;
import co.com.pragma.r2dbc.loantype.entity.LoanTypeEntity;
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
    Mono<LoanType> findByName(String name);
}
