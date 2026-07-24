package ec.samanes.reservas.infrastructure.adapter.out.persistence;

import ec.samanes.reservas.domain.model.Reserva;
import ec.samanes.reservas.domain.ports.out.NotificacionPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Adaptador SALIENTE: implementa {@link NotificacionPort} vía email.
 *
 * Actualmente es un stub (log). Para producción se integraría con SendGrid, AWS SES, o un servicio de mensajería.
 */
@Component
public class NotificacionEmailAdapter implements NotificacionPort {

    private static final Logger log = LoggerFactory.getLogger(NotificacionEmailAdapter.class);

    @Override
    public void notificarReservaCreada(Reserva reserva) {
        log.info("[EMAIL] Reserva creada – usuario: {}, cancha: {}, inicio: {}",
                reserva.getUsuario().getEmail(),
                reserva.getCancha().getNombre(),
                reserva.getFechaHoraInicio());
        // TODO: integrar con proveedor de email (SendGrid, SES, etc.)
    }

    @Override
    public void notificarReservaConfirmada(Reserva reserva) {
        log.info("[EMAIL] Reserva confirmada – ID: {}, monto: ${}",
                reserva.getId(), reserva.getMontoTotal());
    }

    @Override
    public void notificarReservaCancelada(Reserva reserva) {
        log.info("[EMAIL] Reserva cancelada – ID: {}", reserva.getId());
    }

    @Override
    public void notificarRecordatorio(Reserva reserva) {
        log.info("[EMAIL] Recordatorio 24h – cancha: {}, inicio: {}",
                reserva.getCancha().getNombre(), reserva.getFechaHoraInicio());
    }
}
