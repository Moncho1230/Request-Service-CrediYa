package co.com.pragma.r2dbc;

import co.com.pragma.model.loantype.LoanType;
import co.com.pragma.r2dbc.loantype.entity.LoanTypeEntity;
import co.com.pragma.r2dbc.loantype.LoanTypeReactiveRepository;
import co.com.pragma.r2dbc.loantype.LoanTypeReactiveRepositoryAdapter;
import org.junit.jupiter.api.Test;
import org.reactivecommons.utils.ObjectMapper;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.Mockito.*;

class LoanTypeRepositoryAdapterTest {

    @Test
    void findByName_returnsLoanType() {
        LoanTypeReactiveRepository repository = mock(LoanTypeReactiveRepository.class);
        ObjectMapper mapper = mock(ObjectMapper.class);
        LoanTypeEntity entity = new LoanTypeEntity();
        entity.setId("1");
        entity.setName("Personal");
        LoanType loanType = new LoanType();

        when(repository.findByName("Personal")).thenReturn(Mono.just(entity));
        when(mapper.map(entity, LoanType.class)).thenReturn(loanType);

        LoanTypeReactiveRepositoryAdapter adapter = new LoanTypeReactiveRepositoryAdapter(repository, mapper);

        StepVerifier.create(adapter.findByName("Personal"))
                .expectNext(loanType)
                .verifyComplete();
    }

    @Test
    void findByName_notFound() {
        LoanTypeReactiveRepository repository = mock(LoanTypeReactiveRepository.class);
        ObjectMapper mapper = mock(ObjectMapper.class);

        when(repository.findByName("Personal")).thenReturn(Mono.empty());

        LoanTypeReactiveRepositoryAdapter adapter = new LoanTypeReactiveRepositoryAdapter(repository, mapper);

        StepVerifier.create(adapter.findByName("Personal"))
                .verifyComplete();
    }
}
