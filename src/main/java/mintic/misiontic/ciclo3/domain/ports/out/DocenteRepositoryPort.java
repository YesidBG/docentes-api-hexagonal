package mintic.misiontic.ciclo3.domain.ports.out;

import mintic.misiontic.ciclo3.domain.model.Docente;
import java.util.List;
import java.util.Optional;

public interface DocenteRepositoryPort {
    List<Docente> findAll();
    Optional<Docente> findById(Integer id);
    Docente save(Docente docente);
    void deleteById(Integer id);
    boolean existsById(Integer id);
}