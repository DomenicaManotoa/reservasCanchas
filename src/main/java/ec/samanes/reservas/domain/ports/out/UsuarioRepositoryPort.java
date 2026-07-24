package ec.samanes.reservas.domain.ports.out;

import ec.samanes.reservas.domain.model.Usuario;
import java.util.Optional;

/**
 * Puerto SALIENTE – Persistencia de Usuarios.
 */
public interface UsuarioRepositoryPort {

    Usuario guardar(Usuario usuario, String passwordEncriptado);

    Optional<Usuario> buscarPorId(Long id);

    Optional<Usuario> buscarPorEmail(String email);

    boolean existeEmail(String email);

    Usuario actualizar(Long id, Usuario usuario);
}
