package co.com.pragma.api.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Clase de configuración que centraliza los paths de solicitudes
 * para la capa de entry-points (Router).
 *
 * <p>
 * Se usa junto con {@link org.springframework.boot.context.properties.EnableConfigurationProperties}
 * para inyectar valores definidos en el <code>application.yml</code> o <code>application.properties</code>,
 * evitando hardcodear rutas en el código.
 * </p>
 *
 * <p><b>Ejemplo en application.yml:</b></p>
 * <pre>
 * routes:
 *   paths:
 *     loans: /api/v1/solicitud
 * </pre>
 *
 * <p>Con esto, las rutas quedan centralizadas y fáciles de versionar o cambiar.</p>
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "routes.paths")
public class LoanApplicationPath {

    private String loans;
}
