package mintic.misiontic.ciclo3.infrastructure.adapters.out.persistence;

import lombok.RequiredArgsConstructor;
import mintic.misiontic.ciclo3.domain.model.Docente;
import mintic.misiontic.ciclo3.domain.ports.out.DocenteRepositoryPort;
import mintic.misiontic.ciclo3.infrastructure.adapters.out.persistence.mapper.DocentePersistenceMapper;
import mintic.misiontic.ciclo3.infrastructure.adapters.out.persistence.repository.DocenteJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class DocenteRepositoryAdapter implements DocenteRepositoryPort {

    private final DocenteJpaRepository jpaRepository;
    private final DocentePersistenceMapper mapper;

    @Override
    public List<Docente> findAll() {
        return jpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Docente> findById(Integer id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Docente save(Docente docente) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(docente)));
    }

    @Override
    public void deleteById(Integer id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Integer id) {
        return jpaRepository.existsById(id);
    }
}