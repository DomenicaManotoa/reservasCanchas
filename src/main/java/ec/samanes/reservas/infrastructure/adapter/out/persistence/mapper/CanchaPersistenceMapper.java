package ec.samanes.reservas.infrastructure.adapter.out.persistence.mapper;

import ec.samanes.reservas.domain.model.Cancha;
import ec.samanes.reservas.infrastructure.adapter.out.persistence.entity.CanchaEntity;
import org.springframework.stereotype.Component;

/**
 * Mapea entre entidad de dominio {@link Cancha} y entidad JPA {@link CanchaEntity}.
 */
@Component
public class CanchaPersistenceMapper {

    public Cancha toDomain(CanchaEntity entity) {
        if (entity == null) return null;
        return new Cancha(
                entity.getId(),
                entity.getNombre(),
                entity.getSuperficie(),
                entity.getCapacidadJugadores(),
                entity.isDisponible(),
                entity.getPrecioHora()
        );
    }

    public CanchaEntity toEntity(Cancha cancha) {
        if (cancha == null) return null;
        CanchaEntity entity = new CanchaEntity();
        entity.setId(cancha.getId());
        entity.setNombre(cancha.getNombre());
        entity.setSuperficie(cancha.getSuperficie());
        entity.setCapacidadJugadores(cancha.getCapacidadJugadores());
        entity.setDisponible(cancha.isDisponible());
        entity.setPrecioHora(cancha.getPrecioHora());
        return entity;
    }
}
