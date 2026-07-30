package ec.samanes.reservas.domain.model;

public enum EstadoReserva {

    PENDIENTE(true),
    CONFIRMADA(true),
    CANCELADA(false),
    COMPLETADA(false);

    private final boolean cancelable;

    EstadoReserva(boolean cancelable) {
        this.cancelable = cancelable;
    }

    public boolean esCancelable() {
        return cancelable;
    }
}