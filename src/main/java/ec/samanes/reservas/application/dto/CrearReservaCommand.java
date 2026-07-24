package ec.samanes.reservas.application.dto;

import java.time.LocalDateTime;

/**
 * datos necesarios para crear una reserva.
 */
public record CrearReservaCommand(
        Long canchaId,
        Long usuarioId,
        LocalDateTime fechaHoraInicio,
        LocalDateTime fechaHoraFin
) {}
