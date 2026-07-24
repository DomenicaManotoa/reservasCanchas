package ec.samanes.reservas.infrastructure.adapter.in.rest.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * Contiene las validaciones Jakarta Validation.
 */
public record CrearReservaRequest(

        @NotNull(message = "El ID de la cancha es obligatorio")
        Long canchaId,

        @NotNull(message = "La fecha/hora de inicio es obligatoria")
        @Future(message = "La fecha de inicio debe ser futura")
        LocalDateTime fechaHoraInicio,

        @NotNull(message = "La fecha/hora de fin es obligatoria")
        @Future(message = "La fecha de fin debe ser futura")
        LocalDateTime fechaHoraFin
) {}
