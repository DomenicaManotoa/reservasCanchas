package ec.samanes.reservas.domain.ports.out;

import ec.samanes.reservas.domain.model.EstadoReserva;
import ec.samanes.reservas.domain.model.Reserva;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Puerto SALIENTE – Persistencia de Reservas.
 */
public interface ReservaRepositoryPort {

    Reserva guardar(Reserva reserva);

    Optional<Reserva> buscarPorId(Long id);

    List<Reserva> buscarPorUsuarioId(Long usuarioId);

    List<Reserva> buscarPorCanchaId(Long canchaId);

    /**
     * Verifica si existe un solapamiento de horarios para una cancha.
     *
     * @param canchaId ID de la cancha
     * @param inicio   inicio del turno propuesto
     * @param fin      fin del turno propuesto
     * @return true si hay conflicto de horario
     */
    boolean existeConflictoHorario(Long canchaId, LocalDateTime inicio, LocalDateTime fin);

    List<Reserva> buscarPorEstado(EstadoReserva estado);

    void eliminar(Long id);
}
