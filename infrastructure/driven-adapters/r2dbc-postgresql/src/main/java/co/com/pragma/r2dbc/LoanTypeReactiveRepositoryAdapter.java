package co.com.pragma.r2dbc;

import co.com.pragma.model.loantype.LoanType;
import co.com.pragma.model.loantype.gateways.LoanTypeRepository;
import co.com.pragma.r2dbc.entity.LoanTypeEntity;
import co.com.pragma.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

/**
 * Adapter reactivo para operaciones de persistencia de LoanType.
 * Implementa el gateway de dominio {@link LoanTypeRepository} usando R2DBC.
 */
@Repository
public class LoanTypeReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        LoanType,
        LoanTypeEntity,
        String,
        LoanTypeReactiveRepository
> implements LoanTypeRepository {

    /**
     * Constructor para inyección de dependencias.
     * @param repository repositorio reactivo de LoanTypeEntity
     * @param mapper utilitario para mapear entre entidad y modelo de dominio
     */
    public LoanTypeReactiveRepositoryAdapter(LoanTypeReactiveRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, LoanType.class));
    }

    /**
     * Busca un tipo de préstamo por nombre de forma reactiva.
     * @param name nombre del tipo de préstamo
     * @return Mono con el tipo de préstamo si existe, vacío si no
     */
    @Override
    public Mono<LoanType> findByName(String name) {
        return repository.findByName(name)
                .map(entity -> mapper.map(entity, LoanType.class));
    }
}
