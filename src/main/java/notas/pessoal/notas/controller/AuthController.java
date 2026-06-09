package notas.pessoal.notas.controller;

import org.springframework.web.bind.annotation.*;

import notas.pessoal.notas.DTO.User.LoginDTO;
import notas.pessoal.notas.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public String login(
            @RequestBody LoginDTO dto) {

        return authService.login(dto);
    }
}