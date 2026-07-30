package ec.samanes.reservas.infrastructure.adapter.in.rest.mapper;

import ec.samanes.reservas.application.dto.ReservaResponse;
import ec.samanes.reservas.domain.model.Reserva;
import org.springframework.stereotype.Component;

@Component
public class ReservaRestMapper {

    public ReservaResponse toResponse(Reserva reserva) {
        return new ReservaResponse(
                reserva.getId(),
                reserva.getCanchaId(),
                reserva.getCanchaNombre(),
                reserva.getUsuarioId(),
                reserva.getUsuarioNombreCompleto(),
                reserva.getFechaHoraInicio(),
                reserva.getFechaHoraFin(),
                reserva.getEstado(),
                reserva.getMontoTotal().doubleValue(),
                reserva.getFechaCreacion()
        );
    }
}