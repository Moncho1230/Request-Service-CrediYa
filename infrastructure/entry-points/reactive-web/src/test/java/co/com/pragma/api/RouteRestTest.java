package co.com.pragma.api;


import co.com.pragma.api.config.LoanApplicationPath;
import org.junit.jupiter.api.Test;
import org.springframework.web.reactive.function.server.ServerResponse;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.test.web.reactive.server.WebTestClient;

import static org.mockito.Mockito.*;

class RouteRestTest {

    @Test
    void routerFunction_shouldRouteToCreateLoanApplication() {
        // Arrange
        Handler handler = mock(Handler.class);
        LoanApplicationPath loanApplicationPath = mock(LoanApplicationPath.class);
        when(loanApplicationPath.getLoans()).thenReturn("/loans");
        when(handler.createLoanApplication(any()))
                .thenReturn(ServerResponse.ok().build());

        RouterRest routerRest = new RouterRest(loanApplicationPath);
        RouterFunction<ServerResponse> routerFunction = routerRest.routerFunction(handler);

        WebTestClient client = WebTestClient.bindToRouterFunction(routerFunction).build();

        // Act & Assert
        client.post()
                .uri("/loans")
                .exchange()
                .expectStatus().isOk();
    }
}