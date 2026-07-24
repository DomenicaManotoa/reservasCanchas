package ec.samanes.reservas.domain.ports.in;

import ec.samanes.reservas.domain.model.Cancha;
import ec.samanes.reservas.domain.model.TipoSuperficie;
import java.time.LocalDateTime;
import java.util.List;

public interface CanchaUseCase {

    /** Retorna todas las canchas registradas. */
    List<Cancha> listarCanchas();

    /** Retorna canchas disponibles en un rango de fechas. */
    List<Cancha> listarCanchasDisponibles(LocalDateTime inicio, LocalDateTime fin);

    /** Retorna canchas filtradas por tipo de superficie. */
    List<Cancha> listarCanchasPorSuperficie(TipoSuperficie superficie);

    /** Busca una cancha por su ID. */
    Cancha buscarCanchaPorId(Long canchaId);

    /** Registra una nueva cancha (solo administradores). */
    Cancha registrarCancha(Cancha cancha);

    /** Actualiza los datos de una cancha. */
    Cancha actualizarCancha(Long canchaId, Cancha cancha);
}
