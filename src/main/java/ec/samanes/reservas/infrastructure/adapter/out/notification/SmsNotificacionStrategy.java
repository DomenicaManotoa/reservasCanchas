package ec.samanes.reservas.infrastructure.adapter.out.notification;

import ec.samanes.reservas.domain.model.Reserva;
import ec.samanes.reservas.domain.ports.out.NotificacionPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("smsNotificacionStrategy")
public class SmsNotificacionStrategy implements NotificacionPort {

    private static final Logger log = LoggerFactory.getLogger(SmsNotificacionStrategy.class);

    @Override
    public void notificarReservaCreada(Reserva reserva) {
        enviar(reserva.getUsuario().getTelefono(),
                "Reserva creada en %s para el %s.".formatted(
                        reserva.getCancha().getNombre(), reserva.getFechaHoraInicio()));
    }

    @Override
    public void notificarReservaConfirmada(Reserva reserva) {
        enviar(reserva.getUsuario().getTelefono(),
                "Reserva #%d confirmada.".formatted(reserva.getId()));
    }

    @Override
    public void notificarReservaCancelada(Reserva reserva) {
        enviar(reserva.getUsuario().getTelefono(),
                "Reserva #%d cancelada.".formatted(reserva.getId()));
    }

    @Override
    public void notificarRecordatorio(Reserva reserva) {
        enviar(reserva.getUsuario().getTelefono(),
                "Recordatorio: turno en %s el %s.".formatted(
                        reserva.getCancha().getNombre(), reserva.getFechaHoraInicio()));
    }

    private void enviar(String telefono, String mensaje) {
        log.info("[SMS] para={} mensaje='{}'", telefono, mensaje);
    }
}