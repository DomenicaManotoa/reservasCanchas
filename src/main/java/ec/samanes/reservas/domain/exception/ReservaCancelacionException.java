package ec.samanes.reservas.domain.exception;

public class ReservaCancelacionException extends RuntimeException {

    public ReservaCancelacionException(Long reservaId) {
        super("La reserva con ID %d no puede cancelarse en su estado actual.".formatted(reservaId));
    }
}
