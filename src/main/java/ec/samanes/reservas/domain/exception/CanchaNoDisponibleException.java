package ec.samanes.reservas.domain.exception;

/**
 * se lanza cuando se intenta reservaruna cancha que no está disponible en el horario solicitado.
 */
public class CanchaNoDisponibleException extends RuntimeException {

    private final Long canchaId;

    public CanchaNoDisponibleException(Long canchaId) {
        super("La cancha con ID %d no está disponible en el horario solicitado.".formatted(canchaId));
        this.canchaId = canchaId;
    }

    public Long getCanchaId() { return canchaId; }
}
