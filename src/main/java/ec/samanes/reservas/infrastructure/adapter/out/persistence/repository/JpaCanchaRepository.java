package ec.samanes.reservas.infrastructure.adapter.out.persistence.repository;

import ec.samanes.reservas.domain.model.TipoSuperficie;
import ec.samanes.reservas.infrastructure.adapter.out.persistence.entity.CanchaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Spring Data JPA Repository para {@link CanchaEntity}.
 * Detalle interno de infraestructura; el dominio nunca lo referencia.
 */
public interface JpaCanchaRepository extends JpaRepository<CanchaEntity, Long> {

    List<CanchaEntity> findBySuperficie(TipoSuperficie superficie);

    /**
     * Canchas sin reservas activas en el rango solicitado.
     */
    @Query("""
            SELECT c FROM CanchaEntity c
            WHERE c.disponible = true
              AND c.id NOT IN (
                  SELECT r.cancha.id FROM ReservaEntity r
                  WHERE r.estado IN ('PENDIENTE','CONFIRMADA')
                    AND r.fechaHoraInicio < :fin
                    AND r.fechaHoraFin   > :inicio
              )
            """)
    List<CanchaEntity> findDisponibles(@Param("inicio") LocalDateTime inicio,
                                       @Param("fin")    LocalDateTime fin);
}
