package mintic.misiontic.ciclo3.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Docente {
    private Integer id;
    private String nombre;
    private String apellidos;
    private String email;
    private String telefono;
    private String blog;
    private String profesional;
    private String escalafon;
    private String idioma;
    private Integer aniosExperiencia;
    private String areaTrabajo;
}