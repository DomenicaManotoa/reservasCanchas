package ec.samanes.reservas.infrastructure.adapter.out.persistence.mapper;

import ec.samanes.reservas.domain.model.Reserva;
import ec.samanes.reservas.infrastructure.adapter.out.persistence.entity.ReservaEntity;
import org.springframework.stereotype.Component;

@Component
public class ReservaPersistenceMapper {

    private final CanchaPersistenceMapper  canchaMapper;
    private final UsuarioPersistenceMapper usuarioMapper;

    public ReservaPersistenceMapper(CanchaPersistenceMapper canchaMapper,
                                    UsuarioPersistenceMapper usuarioMapper) {
        this.canchaMapper   = canchaMapper;
        this.usuarioMapper  = usuarioMapper;
    }

    public Reserva toDomain(ReservaEntity entity) {
        if (entity == null) return null;
        Reserva reserva = new Reserva();
        reserva.setId(entity.getId());
        reserva.setCancha(canchaMapper.toDomain(entity.getCancha()));
        reserva.setUsuario(usuarioMapper.toDomain(entity.getUsuario()));
        reserva.setFechaHoraInicio(entity.getFechaHoraInicio());
        reserva.setFechaHoraFin(entity.getFechaHoraFin());
        reserva.setEstado(entity.getEstado());
        reserva.setMontoTotal(entity.getMontoTotal());
        reserva.setFechaCreacion(entity.getFechaCreacion());
        return reserva;
    }

    public ReservaEntity toEntity(Reserva reserva) {
        if (reserva == null) return null;
        ReservaEntity entity = new ReservaEntity();
        entity.setId(reserva.getId());
        entity.setCancha(canchaMapper.toEntity(reserva.getCancha()));
        entity.setUsuario(usuarioMapper.toEntity(reserva.getUsuario(), null));
        entity.setFechaHoraInicio(reserva.getFechaHoraInicio());
        entity.setFechaHoraFin(reserva.getFechaHoraFin());
        entity.setEstado(reserva.getEstado());
        entity.setMontoTotal(reserva.getMontoTotal());
        entity.setFechaCreacion(reserva.getFechaCreacion());
        return entity;
    }
}
