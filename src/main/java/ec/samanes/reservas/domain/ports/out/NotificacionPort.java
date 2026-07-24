package ec.samanes.reservas.domain.ports.out;

import ec.samanes.reservas.domain.model.Reserva;

/**
 * Puerto SALIENTE – Envío de notificaciones.
 *
 * El dominio define QUÉ notificaciones necesita enviar;
 * el adaptador concreto (Email, SMS, Push) implementa el CÓMO.
 */
public interface NotificacionPort {

    /** Notifica al usuario que su reserva fue creada exitosamente. */
    void notificarReservaCreada(Reserva reserva);

    /** Notifica la confirmación de pago y reserva. */
    void notificarReservaConfirmada(Reserva reserva);

    /** Notifica la cancelación de la reserva. */
    void notificarReservaCancelada(Reserva reserva);

    /** Envía un recordatorio 24h antes del turno. */
    void notificarRecordatorio(Reserva reserva);
}
