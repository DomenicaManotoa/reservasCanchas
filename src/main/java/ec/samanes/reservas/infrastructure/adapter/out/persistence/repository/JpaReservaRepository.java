package ec.samanes.reservas.infrastructure.adapter.out.persistence.repository;

import ec.samanes.reservas.domain.model.EstadoReserva;
import ec.samanes.reservas.infrastructure.adapter.out.persistence.entity.ReservaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface JpaReservaRepository extends JpaRepository<ReservaEntity, Long> {

    List<ReservaEntity> findByUsuarioId(Long usuarioId);

    List<ReservaEntity> findByCanchaId(Long canchaId);

    List<ReservaEntity> findByEstado(EstadoReserva estado);

    @Query("""
            SELECT COUNT(r) > 0 FROM ReservaEntity r
            WHERE r.cancha.id = :canchaId
              AND r.estado IN ('PENDIENTE','CONFIRMADA')
              AND r.fechaHoraInicio < :fin
              AND r.fechaHoraFin   > :inicio
            """)
    boolean existeConflictoHorario(@Param("canchaId") Long canchaId,
                                   @Param("inicio")   LocalDateTime inicio,
                                   @Param("fin")      LocalDateTime fin);
}
