package ec.samanes.reservas.infrastructure.adapter.out.persistence;

import ec.samanes.reservas.domain.model.Usuario;
import ec.samanes.reservas.domain.ports.out.UsuarioRepositoryPort;
import ec.samanes.reservas.infrastructure.adapter.out.persistence.mapper.UsuarioPersistenceMapper;
import ec.samanes.reservas.infrastructure.adapter.out.persistence.repository.JpaUsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Adaptador SALIENTE: implementa {@link UsuarioRepositoryPort} con JPA.
 * Faltaba este bean — Spring no podía inyectarlo en ApplicationConfig.
 */
@Component
public class UsuarioRepositoryAdapter implements UsuarioRepositoryPort {

    private final JpaUsuarioRepository     jpaRepo;
    private final UsuarioPersistenceMapper mapper;
    private final PasswordEncoder          passwordEncoder;

    public UsuarioRepositoryAdapter(JpaUsuarioRepository jpaRepo,
                                    UsuarioPersistenceMapper mapper,
                                    PasswordEncoder passwordEncoder) {
        this.jpaRepo         = jpaRepo;
        this.mapper          = mapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Usuario guardar(Usuario usuario, String password) {
        String hash = (password != null) ? passwordEncoder.encode(password) : null;
        return mapper.toDomain(jpaRepo.save(mapper.toEntity(usuario, hash)));
    }

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        return jpaRepo.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        return jpaRepo.findByEmail(email).map(mapper::toDomain);
    }

    @Override
    public boolean existeEmail(String email) {
        return jpaRepo.existsByEmail(email);
    }

    @Override
    public Usuario actualizar(Long id, Usuario usuario) {
        return mapper.toDomain(jpaRepo.save(mapper.toEntity(usuario, null)));
    }
}
