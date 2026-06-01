package mintic.misiontic.ciclo3.infrastructure.adapters.in.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UsuarioRequest {
    @NotBlank private String cedula;
    @NotBlank private String clave;
    @NotBlank private String nombre;
    @Email @NotBlank private String email;
    private String password;
}