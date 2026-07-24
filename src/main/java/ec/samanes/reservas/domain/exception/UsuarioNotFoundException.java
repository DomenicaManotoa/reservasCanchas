package ec.samanes.reservas.domain.exception;

public class UsuarioNotFoundException extends RuntimeException {

    public UsuarioNotFoundException(Long id) {
        super("No se encontró el usuario con ID: %d".formatted(id));
    }

    public UsuarioNotFoundException(String email) {
        super("No se encontró el usuario con email: %s".formatted(email));
    }
}
