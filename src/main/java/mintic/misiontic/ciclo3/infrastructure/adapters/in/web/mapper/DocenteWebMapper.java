package mintic.misiontic.ciclo3.infrastructure.adapters.in.web.mapper;

import mintic.misiontic.ciclo3.domain.model.Docente;
import mintic.misiontic.ciclo3.infrastructure.adapters.in.web.dto.DocenteRequest;
import org.springframework.stereotype.Component;

@Component
public class DocenteWebMapper {
    public Docente toDomain(DocenteRequest req) {
        return Docente.builder()
                .nombre(req.getNombre())
                .apellidos(req.getApellidos())
                .email(req.getEmail())
                .telefono(req.getTelefono())
                .blog(req.getBlog())
                .profesional(req.getProfesional())
                .escalafon(req.getEscalafon())
                .idioma(req.getIdioma())
                .aniosExperiencia(req.getAniosExperiencia())
                .areaTrabajo(req.getAreaTrabajo())
                .build();
    }
}