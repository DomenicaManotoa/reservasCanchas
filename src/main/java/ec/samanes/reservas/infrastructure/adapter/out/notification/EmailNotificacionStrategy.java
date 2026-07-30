package ec.samanes.reservas.infrastructure.adapter.out.notification;

import ec.samanes.reservas.domain.model.Reserva;
import ec.samanes.reservas.domain.ports.out.NotificacionPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("emailNotificacionStrategy")
public class EmailNotificacionStrategy implements NotificacionPort {

    private static final Logger log = LoggerFactory.getLogger(EmailNotificacionStrategy.class);

    @Override
    public void notificarReservaCreada(Reserva reserva) {
        enviar(reserva.getUsuario().getEmail(),
                "Reserva creada",
                "Tu reserva en %s para el %s fue registrada.".formatted(
                        reserva.getCancha().getNombre(), reserva.getFechaHoraInicio()));
    }

    @Override
    public void notificarReservaConfirmada(Reserva reserva) {
        enviar(reserva.getUsuario().getEmail(),
                "Reserva confirmada",
                "Tu reserva #%d fue confirmada. Monto: %s".formatted(
                        reserva.getId(), reserva.getMontoTotal()));
    }

    @Override
    public void notificarReservaCancelada(Reserva reserva) {
        enviar(reserva.getUsuario().getEmail(),
                "Reserva cancelada",
                "Tu reserva #%d fue cancelada.".formatted(reserva.getId()));
    }

    @Override
    public void notificarRecordatorio(Reserva reserva) {
        enviar(reserva.getUsuario().getEmail(),
                "Recordatorio de reserva",
                "Recuerda tu turno en %s el %s.".formatted(
                        reserva.getCancha().getNombre(), reserva.getFechaHoraInicio()));
    }

    private void enviar(String destinatario, String asunto, String cuerpo) {
        log.info("[EMAIL] para={} asunto='{}' cuerpo='{}'", destinatario, asunto, cuerpo);
    }
}