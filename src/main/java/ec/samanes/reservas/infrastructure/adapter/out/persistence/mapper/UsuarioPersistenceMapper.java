package ec.samanes.reservas.infrastructure.adapter.out.persistence.mapper;

import ec.samanes.reservas.domain.model.Usuario;
import ec.samanes.reservas.infrastructure.adapter.out.persistence.entity.UsuarioEntity;
import org.springframework.stereotype.Component;

@Component
public class UsuarioPersistenceMapper {

    public Usuario toDomain(UsuarioEntity entity) {
        if (entity == null) return null;
        return new Usuario(
                entity.getId(),
                entity.getNombre(),
                entity.getApellido(),
                entity.getEmail(),
                entity.getTelefono(),
                entity.getRol()
        );
    }

    public UsuarioEntity toEntity(Usuario usuario, String passwordHash) {
        if (usuario == null) return null;
        UsuarioEntity entity = new UsuarioEntity();
        entity.setId(usuario.getId());
        entity.setNombre(usuario.getNombre());
        entity.setApellido(usuario.getApellido());
        entity.setEmail(usuario.getEmail());
        entity.setTelefono(usuario.getTelefono());
        entity.setRol(usuario.getRol());
        entity.setPasswordHash(passwordHash);
        return entity;
    }
}
