package notas.pessoal.notas.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import notas.pessoal.notas.DTO.User.LoginDTO;
import notas.pessoal.notas.entity.User;
import notas.pessoal.notas.exception.InvalidCredentialsException;
import notas.pessoal.notas.repository.UserRepository;
import notas.pessoal.notas.Security.JwtService;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public String login(LoginDTO dto) {

        User user = userRepository
                .findByEmail(dto.getEmail())
                .orElseThrow(() ->
                        new InvalidCredentialsException("Invalid credentials"));

        boolean valid = passwordEncoder.matches(
                dto.getPassword(),
                user.getPassword());

        if (!valid) {
            throw new InvalidCredentialsException("Invalid credentials");
        }

        return jwtService.generateToken(user.getEmail());
    }
}