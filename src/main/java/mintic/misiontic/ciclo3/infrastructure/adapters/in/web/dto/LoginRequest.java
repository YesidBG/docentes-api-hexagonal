package mintic.misiontic.ciclo3.infrastructure.adapters.in.web.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}