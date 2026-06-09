package notas.pessoal.notas.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.Authentication;

import jakarta.validation.Valid;
import notas.pessoal.notas.DTO.User.CreateUserDTO;
import notas.pessoal.notas.DTO.User.UpdateUserDTO;
import notas.pessoal.notas.DTO.User.UserResponseDTO;
import notas.pessoal.notas.service.UserService;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserResponseDTO createUser(
            @Valid @RequestBody CreateUserDTO dto) {

        return userService.createUser(dto);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserResponseDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    @PutMapping("/me")
    public UserResponseDTO updateProfile(
            @RequestBody UpdateUserDTO dto) {

        Authentication auth = SecurityContextHolder.getContext()
                .getAuthentication();

        return userService.updateProfile(
                auth.getName(),
                dto);
    }
}