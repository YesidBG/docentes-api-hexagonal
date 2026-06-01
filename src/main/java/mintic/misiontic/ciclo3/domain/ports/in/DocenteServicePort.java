package mintic.misiontic.ciclo3.domain.ports.in;

import mintic.misiontic.ciclo3.domain.model.Docente;
import java.util.List;
import java.util.Optional;

public interface DocenteServicePort {
    List<Docente> listarDocentes();
    Optional<Docente> buscarPorId(Integer id);
    Docente guardar(Docente docente);
    Docente actualizar(Integer id, Docente docente);
    void eliminar(Integer id);
}