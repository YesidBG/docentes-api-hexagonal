package mintic.misiontic.ciclo3.infrastructure.adapters.in.web.mapper;

import mintic.misiontic.ciclo3.domain.model.Usuario;
import mintic.misiontic.ciclo3.infrastructure.adapters.in.web.dto.UsuarioRequest;
import org.springframework.stereotype.Component;

@Component
public class UsuarioWebMapper {
    public Usuario toDomain(UsuarioRequest req) {
        return Usuario.builder()
                .cedula(req.getCedula())
                .clave(req.getClave())
                .nombre(req.getNombre())
                .email(req.getEmail())
                .password(req.getPassword())
                .build();
    }
}