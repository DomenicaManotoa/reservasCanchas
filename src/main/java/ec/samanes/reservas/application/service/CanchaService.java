package ec.samanes.reservas.application.service;

import ec.samanes.reservas.domain.exception.CanchaNotFoundException;
import ec.samanes.reservas.domain.model.Cancha;
import ec.samanes.reservas.domain.model.TipoSuperficie;
import ec.samanes.reservas.domain.ports.in.CanchaUseCase;
import ec.samanes.reservas.domain.ports.out.CanchaRepositoryPort;

import java.time.LocalDateTime;
import java.util.List;

public class CanchaService implements CanchaUseCase {

    private final CanchaRepositoryPort canchaRepository;

    public CanchaService(CanchaRepositoryPort canchaRepository) {
        this.canchaRepository = canchaRepository;
    }

    @Override
    public List<Cancha> listarCanchas() {
        return canchaRepository.buscarTodas();
    }

    @Override
    public List<Cancha> listarCanchasDisponibles(LocalDateTime inicio, LocalDateTime fin) {
        return canchaRepository.buscarDisponibles(inicio, fin);
    }

    @Override
    public List<Cancha> listarCanchasPorSuperficie(TipoSuperficie superficie) {
        return canchaRepository.buscarPorSuperficie(superficie);
    }

    @Override
    public Cancha buscarCanchaPorId(Long canchaId) {
        return canchaRepository.buscarPorId(canchaId)
                .orElseThrow(() -> new CanchaNotFoundException(canchaId));
    }

    @Override
    public Cancha registrarCancha(Cancha cancha) {
        return canchaRepository.guardar(cancha);
    }

    @Override
    public Cancha actualizarCancha(Long canchaId, Cancha cancha) {
        canchaRepository.buscarPorId(canchaId)
                .orElseThrow(() -> new CanchaNotFoundException(canchaId));
        cancha.setId(canchaId);
        return canchaRepository.guardar(cancha);
    }
}
