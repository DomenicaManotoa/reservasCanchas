package ec.samanes.reservas.infrastructure.adapter.out.notification;

import ec.samanes.reservas.domain.model.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class EmailNotificacionStrategyTest {

    private final EmailNotificacionStrategy strategy = new EmailNotificacionStrategy();

    private Reserva construirReserva() {
        Cancha cancha = new Cancha(1L, "Cancha A", TipoSuperficie.CESPED_SINTETICO,
                10, true, Money.of(15.0));
        Usuario usuario = new Usuario(1L, "Juan", "Pérez",
                "juan@test.com", "0991234567", RolUsuario.CLIENTE);
        return new Reserva(1L, cancha, usuario,
                LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(1));
    }

    @Test
    void notificarReservaCreada_noLanzaExcepcion() {
        assertDoesNotThrow(() -> strategy.notificarReservaCreada(construirReserva()));
    }

    @Test
    void notificarReservaConfirmada_noLanzaExcepcion() {
        assertDoesNotThrow(() -> strategy.notificarReservaConfirmada(construirReserva()));
    }

    @Test
    void notificarReservaCancelada_noLanzaExcepcion() {
        assertDoesNotThrow(() -> strategy.notificarReservaCancelada(construirReserva()));
    }

    @Test
    void notificarRecordatorio_noLanzaExcepcion() {
        assertDoesNotThrow(() -> strategy.notificarRecordatorio(construirReserva()));
    }
}