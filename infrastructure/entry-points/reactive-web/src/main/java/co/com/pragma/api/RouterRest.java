package co.com.pragma.api;

import co.com.pragma.api.config.LoanApplicationPath;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

/**
 * Configuración de rutas para los endpoints reactivos de LoanApplication.
 */
@Configuration
@RequiredArgsConstructor
public class RouterRest {
    private Handler handler;
    private final LoanApplicationPath loanApplicationPath;

    /**
     * Define la función de ruteo para la creación de solicitudes de préstamo.
     * @param handler handler de solicitudes
     * @return función de ruteo
     */
    @Bean
    public RouterFunction<ServerResponse> routerFunction(Handler handler) {
        return route(POST(loanApplicationPath.getLoans()), handler::createLoanApplication);
    }
}
