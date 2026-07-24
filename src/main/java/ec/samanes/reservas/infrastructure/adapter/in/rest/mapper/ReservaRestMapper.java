package ec.samanes.reservas.infrastructure.adapter.in.rest.mapper;

import ec.samanes.reservas.application.dto.ReservaResponse;
import ec.samanes.reservas.domain.model.Reserva;
import org.springframework.stereotype.Component;

@Component
public class ReservaRestMapper {

    public ReservaResponse toResponse(Reserva reserva) {
        return new ReservaResponse(
                reserva.getId(),
                reserva.getCancha().getId(),
                reserva.getCancha().getNombre(),
                reserva.getUsuario().getId(),
                reserva.getUsuario().getNombreCompleto(),
                reserva.getFechaHoraInicio(),
                reserva.getFechaHoraFin(),
                reserva.getEstado(),
                reserva.getMontoTotal(),
                reserva.getFechaCreacion()
        );
    }
}
