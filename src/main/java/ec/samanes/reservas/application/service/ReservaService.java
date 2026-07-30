package ec.samanes.reservas.application.service;

import ec.samanes.reservas.domain.exception.ReservaNotFoundException;
import ec.samanes.reservas.domain.model.Cancha;
import ec.samanes.reservas.domain.model.EstadoReserva;
import ec.samanes.reservas.domain.model.Reserva;
import ec.samanes.reservas.domain.model.Usuario;
import ec.samanes.reservas.domain.ports.in.ReservaUseCase;
import ec.samanes.reservas.domain.ports.out.NotificacionPort;
import ec.samanes.reservas.domain.ports.out.ReservaRepositoryPort;
import ec.samanes.reservas.domain.service.ReservaValidator;

import java.time.LocalDateTime;
import java.util.List;

public class ReservaService implements ReservaUseCase {

    private final ReservaRepositoryPort reservaRepository;
    private final ReservaValidator      reservaValidator;
    private final NotificacionPort      notificacionPort;

    public ReservaService(ReservaRepositoryPort reservaRepository,
                          ReservaValidator reservaValidator,
                          NotificacionPort notificacionPort) {
        this.reservaRepository = reservaRepository;
        this.reservaValidator  = reservaValidator;
        this.notificacionPort  = notificacionPort;
    }

    @Override
    public Reserva crearReserva(Long canchaId, Long usuarioId, LocalDateTime fechaHoraInicio, LocalDateTime fechaHoraFin) {
        Cancha cancha = reservaValidator.validarYObtenerCancha(canchaId, fechaHoraInicio, fechaHoraFin);
        Usuario usuario = reservaValidator.validarYObtenerUsuario(usuarioId);

        Reserva reserva = new Reserva(null, cancha, usuario, fechaHoraInicio, fechaHoraFin);
        Reserva guardada = reservaRepository.guardar(reserva);
        notificacionPort.notificarReservaCreada(guardada);
        return guardada;
    }

    @Override
    public Reserva cancelarReserva(Long reservaId, Long usuarioId) {
        Reserva reserva = reservaRepository.buscarPorId(reservaId)
                .orElseThrow(() -> new ReservaNotFoundException(reservaId));

        reservaValidator.validarCancelacion(reserva);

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
}
