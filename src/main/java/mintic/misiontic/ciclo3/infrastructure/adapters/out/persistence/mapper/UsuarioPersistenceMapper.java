package mintic.misiontic.ciclo3.infrastructure.adapters.out.persistence.mapper;

import mintic.misiontic.ciclo3.domain.model.Usuario;
import mintic.misiontic.ciclo3.infrastructure.adapters.out.persistence.entity.UsuarioEntity;
import org.springframework.stereotype.Component;

@Component
public class UsuarioPersistenceMapper {

    public Usuario toDomain(UsuarioEntity entity) {
        return Usuario.builder()
                .cedula(entity.getCedula())
                .clave(entity.getClave())
                .nombre(entity.getNombre())
                .email(entity.getEmail())
                .password(entity.getPassword())
                .build();
    }

    public UsuarioEntity toEntity(Usuario domain) {
        return UsuarioEntity.builder()
                .cedula(domain.getCedula())
                .clave(domain.getClave())
                .nombre(domain.getNombre())
                .email(domain.getEmail())
                .password(domain.getPassword())
                .build();
    }
}