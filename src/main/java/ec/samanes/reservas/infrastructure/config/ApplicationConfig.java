package ec.samanes.reservas.infrastructure.config;

import ec.samanes.reservas.application.service.CanchaService;
import ec.samanes.reservas.application.service.ReservaService;
import ec.samanes.reservas.domain.ports.in.CanchaUseCase;
import ec.samanes.reservas.domain.ports.in.ReservaUseCase;
import ec.samanes.reservas.domain.ports.out.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de la inyección de dependencias hexagonal.
 *
 * Este es el único lugar donde el framework "conoce" la relación entre
 * puertos e implementaciones. Los servicios de dominio no usan @Service
 * para mantenerse libres de anotaciones Spring.
 */
@Configuration
public class ApplicationConfig {

    /**
     * Inyecta el servicio de reservas conectando los puertos
     * con sus adaptadores concretos.
     */
    @Bean
    public ReservaUseCase reservaUseCase(ReservaRepositoryPort reservaRepo,
                                         CanchaRepositoryPort  canchaRepo,
                                         UsuarioRepositoryPort usuarioRepo,
                                         NotificacionPort      notificacion) {
        return new ReservaService(reservaRepo, canchaRepo, usuarioRepo, notificacion);
    }

    @Bean
    public CanchaUseCase canchaUseCase(CanchaRepositoryPort canchaRepo) {
        return new CanchaService(canchaRepo);
    }
}
