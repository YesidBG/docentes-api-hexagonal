package mintic.misiontic.ciclo3.infrastructure.adapters.in.web;

import lombok.RequiredArgsConstructor;
import mintic.misiontic.ciclo3.domain.ports.in.UsuarioServicePort;
import mintic.misiontic.ciclo3.infrastructure.adapters.in.web.dto.LoginRequest;
import mintic.misiontic.ciclo3.infrastructure.adapters.in.web.dto.LoginResponse;
import mintic.misiontic.ciclo3.infrastructure.config.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UsuarioServicePort usuarioService;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        return usuarioService.buscarPorEmail(request.getEmail())
                .filter(u -> passwordEncoder.matches(
                        request.getPassword(), u.getPassword().trim()))
                .map(u -> ResponseEntity.ok(new LoginResponse(
                        jwtUtil.generateToken(u.getEmail()),
                        u.getCedula(),
                        u.getNombre(),
                        u.getEmail()
                )))
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
    }
}