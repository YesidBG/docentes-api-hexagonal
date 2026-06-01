package mintic.misiontic.ciclo3.application.services;

import lombok.RequiredArgsConstructor;
import mintic.misiontic.ciclo3.domain.model.Usuario;
import mintic.misiontic.ciclo3.domain.ports.in.UsuarioServicePort;
import mintic.misiontic.ciclo3.domain.ports.out.UsuarioRepositoryPort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsuarioService implements UsuarioServicePort {

    private final UsuarioRepositoryPort repositoryPort;
    private final PasswordEncoder passwordEncoder;

    @Override
    public List<Usuario> listarUsuarios() {
        return repositoryPort.findAll();
    }

    @Override
    public Optional<Usuario> buscarPorCedula(String cedula) {
        return repositoryPort.findByCedula(cedula);
    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        return repositoryPort.findByEmail(email);
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        if (usuario.getPassword() != null && !usuario.getPassword().isEmpty()) {
            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        }
        return repositoryPort.save(usuario);
    }

    @Override
    public Usuario actualizar(String cedula, Usuario usuario) {
        usuario.setCedula(cedula);
        if (usuario.getPassword() != null && !usuario.getPassword().isEmpty()) {
            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        }
        return repositoryPort.save(usuario);
    }

    @Override
    public void eliminar(String cedula) {
        repositoryPort.deleteByCedula(cedula);
    }
}