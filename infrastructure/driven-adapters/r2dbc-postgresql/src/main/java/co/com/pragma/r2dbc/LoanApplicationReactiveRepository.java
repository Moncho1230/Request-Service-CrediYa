package co.com.pragma.r2dbc;

import co.com.pragma.r2dbc.entity.LoanApplicationEntity;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

/**
 * Repositorio reactivo para operaciones CRUD sobre LoanApplicationEntity.
 */
public interface LoanApplicationReactiveRepository extends ReactiveCrudRepository<LoanApplicationEntity, String>,
        ReactiveQueryByExampleExecutor<LoanApplicationEntity> {
}
