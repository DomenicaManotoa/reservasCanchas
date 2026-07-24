package ec.samanes.reservas.domain.exception;

public class CanchaNotFoundException extends RuntimeException {

    private final Long canchaId;

    public CanchaNotFoundException(Long canchaId) {
        super("No se encontró la cancha con ID: %d".formatted(canchaId));
        this.canchaId = canchaId;
    }

    public Long getCanchaId() { return canchaId; }
}
