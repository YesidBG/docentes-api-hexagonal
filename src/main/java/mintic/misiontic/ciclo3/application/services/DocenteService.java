package mintic.misiontic.ciclo3.application.services;

import lombok.RequiredArgsConstructor;
import mintic.misiontic.ciclo3.domain.model.Docente;
import mintic.misiontic.ciclo3.domain.ports.in.DocenteServicePort;
import mintic.misiontic.ciclo3.domain.ports.out.DocenteRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DocenteService implements DocenteServicePort {

    private final DocenteRepositoryPort repositoryPort;

    @Override
    public List<Docente> listarDocentes() {
        return repositoryPort.findAll();
    }

    @Override
    public Optional<Docente> buscarPorId(Integer id) {
        return repositoryPort.findById(id);
    }

    @Override
    public Docente guardar(Docente docente) {
        return repositoryPort.save(docente);
    }

    @Override
    public Docente actualizar(Integer id, Docente docente) {
        docente.setId(id);
        return repositoryPort.save(docente);
    }

    @Override
    public void eliminar(Integer id) {
        repositoryPort.deleteById(id);
    }
}