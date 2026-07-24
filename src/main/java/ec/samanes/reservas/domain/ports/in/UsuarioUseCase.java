package ec.samanes.reservas.domain.ports.in;

import ec.samanes.reservas.domain.model.Usuario;

public interface UsuarioUseCase {

    /** Registra un nuevo usuario en el sistema. */
    Usuario registrarUsuario(Usuario usuario, String password);

    /** Retorna el perfil de un usuario por su ID. */
    Usuario buscarUsuarioPorId(Long usuarioId);

    /** Retorna un usuario por su email (usado en autenticación). */
    Usuario buscarUsuarioPorEmail(String email);

    /** Actualiza los datos del perfil de un usuario. */
    Usuario actualizarPerfil(Long usuarioId, Usuario usuario);
}
