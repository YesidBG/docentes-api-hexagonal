package mintic.misiontic.ciclo3.infrastructure.adapters.out.persistence;

import lombok.RequiredArgsConstructor;
import mintic.misiontic.ciclo3.domain.model.Usuario;
import mintic.misiontic.ciclo3.domain.ports.out.UsuarioRepositoryPort;
import mintic.misiontic.ciclo3.infrastructure.adapters.out.persistence.mapper.UsuarioPersistenceMapper;
import mintic.misiontic.ciclo3.infrastructure.adapters.out.persistence.repository.UsuarioJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class UsuarioRepositoryAdapter implements UsuarioRepositoryPort {

    private final UsuarioJpaRepository jpaRepository;
    private final UsuarioPersistenceMapper mapper;

    @Override
    public List<Usuario> findAll() {
        return jpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Usuario> findByCedula(String cedula) {
        return jpaRepository.findById(cedula).map(mapper::toDomain);
    }

    @Override
    public Optional<Usuario> findByEmail(String email) {
        return jpaRepository.findByEmail(email).map(mapper::toDomain);
    }

    @Override
    public Usuario save(Usuario usuario) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(usuario)));
    }

    @Override
    public void deleteByCedula(String cedula) {
        jpaRepository.deleteById(cedula);
    }

    @Override
    public boolean existsByCedula(String cedula) {
        return jpaRepository.existsById(cedula);
    }
}