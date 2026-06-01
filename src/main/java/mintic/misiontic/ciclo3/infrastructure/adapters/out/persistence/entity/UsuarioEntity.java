package mintic.misiontic.ciclo3.infrastructure.adapters.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "usuarios")
public class UsuarioEntity {

    @Id
    private String cedula;
    private String clave;
    private String nombre;
    private String email;

    @Column(name = "password", length = 255, nullable = true)
    private String password;
}