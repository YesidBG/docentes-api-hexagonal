package mintic.misiontic.ciclo3.infrastructure.adapters.in.web.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponse {
    private String token;
    private String cedula;
    private String nombre;
    private String email;
}