
package co.com.pragma.model.loanapplication.gateways;

import co.com.pragma.model.dto.PaginationParams;
import co.com.pragma.model.dto.PaginationResponse;
import co.com.pragma.model.loanapplication.LoanApplication;
import co.com.pragma.model.loanapplication.dto.ApplicationDetails;
import co.com.pragma.model.loanapplication.dto.ApplicationFilter;
import reactor.core.publisher.Mono;

public interface LoanApplicationRepository {
	Mono<LoanApplication> save(LoanApplication loanApplication);

    Mono<PaginationResponse<ApplicationDetails>> findByFilter(ApplicationFilter applicationFilter, PaginationParams paginationParams);

}
