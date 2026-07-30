package ec.samanes.reservas.infrastructure.config;

import ec.samanes.reservas.application.service.CanchaService;
import ec.samanes.reservas.application.service.ReservaService;
import ec.samanes.reservas.domain.ports.in.CanchaUseCase;
import ec.samanes.reservas.domain.ports.in.ReservaUseCase;
import ec.samanes.reservas.domain.ports.out.*;
import ec.samanes.reservas.domain.service.ReservaValidator;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public ReservaValidator reservaValidator(ReservaRepositoryPort reservaRepo,
                                             CanchaRepositoryPort  canchaRepo,
                                             UsuarioRepositoryPort usuarioRepo) {
        return new ReservaValidator(reservaRepo, canchaRepo, usuarioRepo);
    }

    @Bean
    public ReservaUseCase reservaUseCase(ReservaRepositoryPort reservaRepo,
                                         ReservaValidator reservaValidator,
                                         @Qualifier("emailNotificacionStrategy") NotificacionPort notificacion) {
        return new ReservaService(reservaRepo, reservaValidator, notificacion);
    }

    @Bean
    public CanchaUseCase canchaUseCase(CanchaRepositoryPort canchaRepo) {
        return new CanchaService(canchaRepo);
    }
}
