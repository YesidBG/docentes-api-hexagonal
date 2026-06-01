package mintic.misiontic.ciclo3.domain.ports.in;

import mintic.misiontic.ciclo3.domain.model.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioServicePort {
    List<Usuario> listarUsuarios();
    Optional<Usuario> buscarPorCedula(String cedula);
    Usuario guardar(Usuario usuario);
    Usuario actualizar(String cedula, Usuario usuario);
    void eliminar(String cedula);
    Optional<Usuario> buscarPorEmail(String email);
}