package mintic.misiontic.ciclo3.domain.ports.out;

import mintic.misiontic.ciclo3.domain.model.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioRepositoryPort {
    List<Usuario> findAll();
    Optional<Usuario> findByCedula(String cedula);
    Optional<Usuario> findByEmail(String email);
    Usuario save(Usuario usuario);
    void deleteByCedula(String cedula);
    boolean existsByCedula(String cedula);
}