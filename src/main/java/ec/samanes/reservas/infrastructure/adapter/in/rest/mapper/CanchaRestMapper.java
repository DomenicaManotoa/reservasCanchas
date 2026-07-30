package ec.samanes.reservas.infrastructure.adapter.in.rest.mapper;

import ec.samanes.reservas.application.dto.CanchaResponse;
import ec.samanes.reservas.domain.model.Cancha;
import org.springframework.stereotype.Component;

@Component
public class CanchaRestMapper {

    public CanchaResponse toResponse(Cancha cancha) {
        return new CanchaResponse(
                cancha.getId(),
                cancha.getNombre(),
                cancha.getSuperficie(),
                cancha.getCapacidadJugadores(),
                cancha.isDisponible(),
                cancha.getPrecioHora().doubleValue()
        );
    }
}