package ec.samanes.reservas.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de la documentación OpenAPI / Swagger UI.
 * Accesible en: http://localhost:8080/swagger-ui.html
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Parque Samanes – API de Reservas")
                        .version("1.0.0")
                        .description("""
                                API REST para la gestión de reservas de canchas de fútbol.
                                Implementada con Arquitectura Hexagonal (Ports and Adapters).
                                """)
                        .contact(new Contact()
                                .name("Equipo Samanes")
                                .email("dev@samanes.ec")));
    }
}
