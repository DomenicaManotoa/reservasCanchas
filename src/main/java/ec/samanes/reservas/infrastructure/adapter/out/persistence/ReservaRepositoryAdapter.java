package ec.samanes.reservas.infrastructure.adapter.out.persistence;

import ec.samanes.reservas.domain.model.EstadoReserva;
import ec.samanes.reservas.domain.model.Reserva;
import ec.samanes.reservas.domain.ports.out.ReservaRepositoryPort;
import ec.samanes.reservas.infrastructure.adapter.out.persistence.mapper.ReservaPersistenceMapper;
import ec.samanes.reservas.infrastructure.adapter.out.persistence.repository.JpaReservaRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Adaptador SALIENTE: implementa {@link ReservaRepositoryPort} con JPA.
 */
@Component
public class ReservaRepositoryAdapter implements ReservaRepositoryPort {

    private final JpaReservaRepository jpaRepo;
    private final ReservaPersistenceMapper mapper;

    public ReservaRepositoryAdapter(JpaReservaRepository jpaRepo, ReservaPersistenceMapper mapper) {
        this.jpaRepo = jpaRepo;
        this.mapper  = mapper;
    }

    @Override
    public Reserva guardar(Reserva reserva) {
        return mapper.toDomain(jpaRepo.save(mapper.toEntity(reserva)));
    }

    @Override
    public Optional<Reserva> buscarPorId(Long id) {
        return jpaRepo.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Reserva> buscarPorUsuarioId(Long usuarioId) {
        return jpaRepo.findByUsuarioId(usuarioId).stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Reserva> buscarPorCanchaId(Long canchaId) {
        return jpaRepo.findByCanchaId(canchaId).stream().map(mapper::toDomain).toList();
    }

    @Override
    public boolean existeConflictoHorario(Long canchaId, LocalDateTime inicio, LocalDateTime fin) {
        return jpaRepo.existeConflictoHorario(canchaId, inicio, fin);
    }

    @Override
    public List<Reserva> buscarPorEstado(EstadoReserva estado) {
        return jpaRepo.findByEstado(estado).stream().map(mapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long id) {
        jpaRepo.deleteById(id);
    }
}
