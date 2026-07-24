package ec.samanes.reservas.infrastructure.adapter.out.persistence;

import ec.samanes.reservas.domain.model.Cancha;
import ec.samanes.reservas.domain.model.TipoSuperficie;
import ec.samanes.reservas.domain.ports.out.CanchaRepositoryPort;
import ec.samanes.reservas.infrastructure.adapter.out.persistence.mapper.CanchaPersistenceMapper;
import ec.samanes.reservas.infrastructure.adapter.out.persistence.repository.JpaCanchaRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class CanchaRepositoryAdapter implements CanchaRepositoryPort {

    private final JpaCanchaRepository jpaRepo;
    private final CanchaPersistenceMapper mapper;

    public CanchaRepositoryAdapter(JpaCanchaRepository jpaRepo, CanchaPersistenceMapper mapper) {
        this.jpaRepo = jpaRepo;
        this.mapper  = mapper;
    }

    @Override
    public Cancha guardar(Cancha cancha) {
        return mapper.toDomain(jpaRepo.save(mapper.toEntity(cancha)));
    }

    @Override
    public Optional<Cancha> buscarPorId(Long id) {
        return jpaRepo.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Cancha> buscarTodas() {
        return jpaRepo.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Cancha> buscarDisponibles(LocalDateTime inicio, LocalDateTime fin) {
        return jpaRepo.findDisponibles(inicio, fin).stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Cancha> buscarPorSuperficie(TipoSuperficie superficie) {
        return jpaRepo.findBySuperficie(superficie).stream().map(mapper::toDomain).toList();
    }

    @Override
    public void eliminar(Long id) {
        jpaRepo.deleteById(id);
    }
}
