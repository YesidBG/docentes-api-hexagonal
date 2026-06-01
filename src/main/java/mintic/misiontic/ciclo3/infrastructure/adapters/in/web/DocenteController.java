package mintic.misiontic.ciclo3.infrastructure.adapters.in.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mintic.misiontic.ciclo3.domain.model.Docente;
import mintic.misiontic.ciclo3.domain.ports.in.DocenteServicePort;
import mintic.misiontic.ciclo3.infrastructure.adapters.in.web.dto.DocenteRequest;
import mintic.misiontic.ciclo3.infrastructure.adapters.in.web.mapper.DocenteWebMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/docentes")
@RequiredArgsConstructor
public class DocenteController {

    private final DocenteServicePort docenteService;
    private final DocenteWebMapper mapper;

    // GET /api/docentes — Listar todos
    @GetMapping
    public ResponseEntity<List<Docente>> listar() {
        return ResponseEntity.ok(docenteService.listarDocentes());
    }

    // GET /api/docentes/{id} — Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Docente> buscar(@PathVariable Integer id) {
        return docenteService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/docentes — Crear
    @PostMapping
    public ResponseEntity<Docente> crear(@Valid @RequestBody DocenteRequest request) {
        Docente creado = docenteService.guardar(mapper.toDomain(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // PUT /api/docentes/{id} — Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Docente> actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody DocenteRequest request) {
        return ResponseEntity.ok(docenteService.actualizar(id, mapper.toDomain(request)));
    }

    // DELETE /api/docentes/{id} — Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        docenteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}