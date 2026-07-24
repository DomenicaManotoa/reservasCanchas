package ec.samanes.reservas.domain.ports.in;

import ec.samanes.reservas.domain.model.Reserva;
import java.time.LocalDateTime;
import java.util.List;

public interface ReservaUseCase {

    /**
     * Crea una nueva reserva para una cancha.
     *
     * @param canchaId       ID de la cancha a reservar
     * @param usuarioId      ID del usuario que reserva
     * @param fechaHoraInicio inicio del turno
     * @param fechaHoraFin   fin del turno
     * @return la reserva creada con estado PENDIENTE
     */
    Reserva crearReserva(Long canchaId, Long usuarioId,
                         LocalDateTime fechaHoraInicio, LocalDateTime fechaHoraFin);

    /**
     * Cancela una reserva existente.
     *
     * @param reservaId ID de la reserva a cancelar
     * @param usuarioId ID del usuario que solicita la cancelación
     * @return la reserva actualizada con estado CANCELADA
     */
    Reserva cancelarReserva(Long reservaId, Long usuarioId);

    /**
     * Confirma una reserva tras recibir el pago.
     *
     * @param reservaId ID de la reserva a confirmar
     * @return la reserva con estado CONFIRMADA
     */
    Reserva confirmarReserva(Long reservaId);

    /**
     * Retorna todas las reservas de un usuario.
     *
     * @param usuarioId ID del usuario
     * @return lista de reservas (puede estar vacía)
     */
    List<Reserva> listarReservasPorUsuario(Long usuarioId);

    /**
     * Busca una reserva por su ID.
     *
     * @param reservaId ID de la reserva
     * @return la reserva encontrada
     */
    Reserva buscarReservaPorId(Long reservaId);
}
