package co.com.pragma.r2dbc;
import co.com.pragma.model.loantype.LoanType;
import co.com.pragma.r2dbc.entity.LoanTypeEntity;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;


public interface LoanTypeReactiveRepository extends ReactiveCrudRepository<LoanTypeEntity, String>,
        ReactiveQueryByExampleExecutor<LoanTypeEntity> {

        Mono<LoanType> findByName(String name);
}
