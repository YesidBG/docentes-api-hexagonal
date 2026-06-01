package mintic.misiontic.ciclo3.infrastructure.adapters.out.persistence.repository;

import mintic.misiontic.ciclo3.infrastructure.adapters.out.persistence.entity.DocenteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocenteJpaRepository extends JpaRepository<DocenteEntity, Integer> {
}