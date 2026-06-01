package mintic.misiontic.ciclo3.infrastructure.adapters.in.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mintic.misiontic.ciclo3.domain.model.Usuario;
import mintic.misiontic.ciclo3.domain.ports.in.UsuarioServicePort;
import mintic.misiontic.ciclo3.infrastructure.adapters.in.web.dto.UsuarioRequest;
import mintic.misiontic.ciclo3.infrastructure.adapters.in.web.mapper.UsuarioWebMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioServicePort usuarioService;
    private final UsuarioWebMapper mapper;

    // GET /api/usuarios — Listar todos
    @GetMapping
    public ResponseEntity<List<Usuario>> listar() {
        return ResponseEntity.ok(usuarioService.listarUsuarios());
    }

    // GET /api/usuarios/{cedula} — Buscar por cédula
    @GetMapping("/{cedula}")
    public ResponseEntity<Usuario> buscar(@PathVariable String cedula) {
        return usuarioService.buscarPorCedula(cedula)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/usuarios — Crear
    @PostMapping
    public ResponseEntity<Usuario> crear(@Valid @RequestBody UsuarioRequest request) {
        Usuario creado = usuarioService.guardar(mapper.toDomain(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // PUT /api/usuarios/{cedula} — Actualizar
    @PutMapping("/{cedula}")
    public ResponseEntity<Usuario> actualizar(
            @PathVariable String cedula,
            @Valid @RequestBody UsuarioRequest request) {
        return ResponseEntity.ok(usuarioService.actualizar(cedula, mapper.toDomain(request)));
    }

    // DELETE /api/usuarios/{cedula} — Eliminar
    @DeleteMapping("/{cedula}")
    public ResponseEntity<Void> eliminar(@PathVariable String cedula) {
        usuarioService.eliminar(cedula);
        return ResponseEntity.noContent().build();
    }
}