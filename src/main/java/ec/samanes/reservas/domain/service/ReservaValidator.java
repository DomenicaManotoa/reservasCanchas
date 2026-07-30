package ec.samanes.reservas.domain.service;

import ec.samanes.reservas.domain.exception.CanchaNoDisponibleException;
import ec.samanes.reservas.domain.exception.CanchaNotFoundException;
import ec.samanes.reservas.domain.exception.ReservaCancelacionException;
import ec.samanes.reservas.domain.exception.UsuarioNotFoundException;
import ec.samanes.reservas.domain.model.Cancha;
import ec.samanes.reservas.domain.model.Reserva;
import ec.samanes.reservas.domain.model.Usuario;
import ec.samanes.reservas.domain.ports.out.CanchaRepositoryPort;
import ec.samanes.reservas.domain.ports.out.ReservaRepositoryPort;
import ec.samanes.reservas.domain.ports.out.UsuarioRepositoryPort;

import java.time.LocalDateTime;

public class ReservaValidator {

    private final ReservaRepositoryPort reservaRepository;
    private final CanchaRepositoryPort  canchaRepository;
    private final UsuarioRepositoryPort usuarioRepository;

    public ReservaValidator(ReservaRepositoryPort reservaRepository,
                             CanchaRepositoryPort canchaRepository,
                             UsuarioRepositoryPort usuarioRepository) {
        this.reservaRepository = reservaRepository;
        this.canchaRepository  = canchaRepository;
        this.usuarioRepository = usuarioRepository;
    }
    public Cancha validarYObtenerCancha(Long canchaId, LocalDateTime inicio, LocalDateTime fin) {
        Cancha cancha = canchaRepository.buscarPorId(canchaId)
                .orElseThrow(() -> new CanchaNotFoundException(canchaId));

        if (!cancha.puedeReservarse()) {
            throw new CanchaNoDisponibleException(canchaId);
        }
        if (reservaRepository.existeConflictoHorario(canchaId, inicio, fin)) {
            throw new CanchaNoDisponibleException(canchaId);
        }
        return cancha;
    }

    public Usuario validarYObtenerUsuario(Long usuarioId) {
        return usuarioRepository.buscarPorId(usuarioId)
                .orElseThrow(() -> new UsuarioNotFoundException(usuarioId));
    }

    public void validarCancelacion(Reserva reserva) {
        if (!reserva.puedeCancelarse()) {
            throw new ReservaCancelacionException(reserva.getId());
        }
    }
}