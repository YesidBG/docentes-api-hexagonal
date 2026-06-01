package mintic.misiontic.ciclo3.infrastructure.adapters.out.persistence.mapper;

import mintic.misiontic.ciclo3.domain.model.Docente;
import mintic.misiontic.ciclo3.infrastructure.adapters.out.persistence.entity.DocenteEntity;
import org.springframework.stereotype.Component;

@Component
public class DocentePersistenceMapper {

    public Docente toDomain(DocenteEntity entity) {
        return Docente.builder()
                .id(entity.getId())
                .nombre(entity.getNombre())
                .apellidos(entity.getApellidos())
                .email(entity.getEmail())
                .telefono(entity.getTelefono())
                .blog(entity.getBlog())
                .profesional(entity.getProfesional())
                .escalafon(entity.getEscalafon())
                .idioma(entity.getIdioma())
                .aniosExperiencia(entity.getAniosExperiencia())
                .areaTrabajo(entity.getAreaTrabajo())
                .build();
    }

    public DocenteEntity toEntity(Docente domain) {
        return DocenteEntity.builder()
                .id(domain.getId())
                .nombre(domain.getNombre())
                .apellidos(domain.getApellidos())
                .email(domain.getEmail())
                .telefono(domain.getTelefono())
                .blog(domain.getBlog())
                .profesional(domain.getProfesional())
                .escalafon(domain.getEscalafon())
                .idioma(domain.getIdioma())
                .aniosExperiencia(domain.getAniosExperiencia())
                .areaTrabajo(domain.getAreaTrabajo())
                .build();
    }
}