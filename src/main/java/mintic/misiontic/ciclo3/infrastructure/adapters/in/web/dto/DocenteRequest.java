package mintic.misiontic.ciclo3.infrastructure.adapters.in.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DocenteRequest {
    @NotBlank private String nombre;
    @NotBlank private String apellidos;
    @Email @NotBlank private String email;
    @NotBlank private String telefono;
    private String blog;
    @NotBlank private String profesional;
    @NotBlank private String escalafon;
    @NotBlank private String idioma;
    private Integer aniosExperiencia;
    @NotBlank private String areaTrabajo;
}