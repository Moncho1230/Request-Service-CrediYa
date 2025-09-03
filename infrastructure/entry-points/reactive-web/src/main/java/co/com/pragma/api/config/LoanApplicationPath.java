package co.com.pragma.api.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Configuración centralizada de paths para endpoints de LoanApplication.
 * Permite definir rutas desde archivos de propiedades.
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "routes.paths")
public class LoanApplicationPath {
    private String loans;
}
