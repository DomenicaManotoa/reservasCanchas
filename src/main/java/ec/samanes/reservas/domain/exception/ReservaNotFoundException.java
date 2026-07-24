package ec.samanes.reservas.domain.exception;

public class ReservaNotFoundException extends RuntimeException {

    private final Long reservaId;

    public ReservaNotFoundException(Long reservaId) {
        super("No se encontró la reserva con ID: %d".formatted(reservaId));
        this.reservaId = reservaId;
    }

    public Long getReservaId() { return reservaId; }
}
