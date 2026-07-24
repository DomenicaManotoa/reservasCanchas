package ec.samanes.reservas.application.service;

import ec.samanes.reservas.domain.exception.*;
import ec.samanes.reservas.domain.model.*;
import ec.samanes.reservas.domain.ports.in.ReservaUseCase;
import ec.samanes.reservas.domain.ports.out.*;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Component;

public class ReservaService implements ReservaUseCase {

    // Puertos salientes inyectados por el contenedor de IoC
    private final ReservaRepositoryPort reservaRepository;
    private final CanchaRepositoryPort  canchaRepository;
    private final UsuarioRepositoryPort usuarioRepository;
    private final NotificacionPort      notificacionPort;

    public ReservaService(ReservaRepositoryPort reservaRepository,
                          CanchaRepositoryPort canchaRepository,
                          UsuarioRepositoryPort usuarioRepository,
                          NotificacionPort notificacionPort) {
        this.reservaRepository = reservaRepository;
        this.canchaRepository  = canchaRepository;
        this.usuarioRepository = usuarioRepository;
        this.notificacionPort  = notificacionPort;
    }

    @Override
    public Reserva crearReserva(Long canchaId, Long usuarioId, LocalDateTime fechaHoraInicio, LocalDateTime fechaHoraFin) {
        Cancha cancha = obtenerCanchaDisponible(canchaId, fechaHoraInicio, fechaHoraFin);
        Usuario usuario = obtenerUsuario(usuarioId);
        Reserva reserva = new Reserva(null, cancha, usuario, fechaHoraInicio, fechaHoraFin);
        Reserva guardada = reservaRepository.guardar(reserva);
        notificacionPort.notificarReservaCreada(guardada);
        return guardada;
    }

private Cancha obtenerCanchaDisponible(Long canchaId, LocalDateTime inicio, LocalDateTime fin) {
    Cancha cancha = canchaRepository.buscarPorId(canchaId)
            .orElseThrow(() -> new CanchaNotFoundException(canchaId));
    if (!cancha.puedeReservarse())
        throw new CanchaNoDisponibleException(canchaId);
    if (reservaRepository.existeConflictoHorario(canchaId, inicio, fin))
        throw new CanchaNoDisponibleException(canchaId);
    return cancha;
}

private Usuario obtenerUsuario(Long usuarioId) {
    return usuarioRepository.buscarPorId(usuarioId)
            .orElseThrow(() -> new UsuarioNotFoundException(usuarioId));
}

    @Override
    public Reserva cancelarReserva(Long reservaId, Long usuarioId) {
        Reserva reserva = reservaRepository.buscarPorId(reservaId)
                .orElseThrow(() -> new ReservaNotFoundException(reservaId));

        if (!reserva.puedeCancelarse()) {
            throw new ReservaCancelacionException(reservaId);
        }

        reserva.setEstado(EstadoReserva.CANCELADA);
        Reserva actualizada = reservaRepository.guardar(reserva);
        notificacionPort.notificarReservaCancelada(actualizada);

        return actualizada;
    }

    @Override
    public Reserva confirmarReserva(Long reservaId) {
        Reserva reserva = reservaRepository.buscarPorId(reservaId)
                .orElseThrow(() -> new ReservaNotFoundException(reservaId));

        reserva.setEstado(EstadoReserva.CONFIRMADA);
        Reserva actualizada = reservaRepository.guardar(reserva);
        notificacionPort.notificarReservaConfirmada(actualizada);

        return actualizada;
    }

    @Override
    public List<Reserva> listarReservasPorUsuario(Long usuarioId) {
        return reservaRepository.buscarPorUsuarioId(usuarioId);
    }

    @Override
    public Reserva buscarReservaPorId(Long reservaId) {
        return reservaRepository.buscarPorId(reservaId)
                .orElseThrow(() -> new ReservaNotFoundException(reservaId));
    }

    @Component
    public class ReservaValidator {
    
        private final ReservaRepositoryPort reservaRepository;
    
        public ReservaValidator(ReservaRepositoryPort reservaRepository) {
            this.reservaRepository = reservaRepository;
        }
    
        public void validarDisponibilidad(Cancha cancha, Long canchaId,
                                          LocalDateTime inicio, LocalDateTime fin) {
            if (!cancha.estaDisponibleParaReserva())
                throw new CanchaNoDisponibleException(canchaId);
            if (reservaRepository.existeConflictoHorario(canchaId, inicio, fin))
                throw new CanchaNoDisponibleException(canchaId);
        }
    
        public void validarCancelacion(Reserva reserva) {
            if (!reserva.puedeCancelarse())
                throw new ReservaCancelacionException(reserva.getId());
        }
    }
}
