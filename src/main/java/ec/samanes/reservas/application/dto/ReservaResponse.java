package ec.samanes.reservas.application.dto;

import ec.samanes.reservas.domain.model.EstadoReserva;
import java.time.LocalDateTime;

/**
 * DTO de respuesta para operaciones de reserva.
 */
public record ReservaResponse(
        Long id,
        Long canchaId,
        String nombreCancha,
        Long usuarioId,
        String nombreUsuario,
        LocalDateTime fechaHoraInicio,
        LocalDateTime fechaHoraFin,
        EstadoReserva estado,
        double montoTotal,
        LocalDateTime fechaCreacion
) {}
