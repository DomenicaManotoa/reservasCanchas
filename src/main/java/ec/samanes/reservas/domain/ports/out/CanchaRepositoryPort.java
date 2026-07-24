package ec.samanes.reservas.domain.ports.out;

import ec.samanes.reservas.domain.model.Cancha;
import ec.samanes.reservas.domain.model.TipoSuperficie;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Puerto SALIENTE – Persistencia de Canchas.
 */
public interface CanchaRepositoryPort {

    Cancha guardar(Cancha cancha);

    Optional<Cancha> buscarPorId(Long id);

    List<Cancha> buscarTodas();

    List<Cancha> buscarDisponibles(LocalDateTime inicio, LocalDateTime fin);

    List<Cancha> buscarPorSuperficie(TipoSuperficie superficie);

    void eliminar(Long id);
}
