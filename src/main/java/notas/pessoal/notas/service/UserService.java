package notas.pessoal.notas.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import notas.pessoal.notas.DTO.User.CreateUserDTO;
import notas.pessoal.notas.DTO.User.UpdateUserDTO;
import notas.pessoal.notas.DTO.User.UserResponseDTO;
import notas.pessoal.notas.entity.User;
import notas.pessoal.notas.exception.EmailAlreadyExistsException;
import notas.pessoal.notas.exception.UsernameAlreadyExistsException;
import notas.pessoal.notas.repository.UserRepository;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDTO createUser(CreateUserDTO dto) {

        boolean emailExists = userRepository.existsByEmail(dto.getEmail());

        if (emailExists) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        boolean usernameExists = userRepository.existsByUsername(dto.getUsername());

        if (usernameExists) {
            throw new UsernameAlreadyExistsException("Username already exists");
        }

        User user = new User();

        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());

        // HASH PASSWORD HERE
        user.setPassword(
                passwordEncoder.encode(dto.getPassword()));

        user.setRole("USER".toUpperCase(Locale.ROOT));

        User savedUser = userRepository.save(user);

        return new UserResponseDTO(
                savedUser.getId(),
                savedUser.getUsername(),
                savedUser.getEmail(),
                savedUser.getRole(),
                savedUser.getCreatedAt());
    }

    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(user -> new UserResponseDTO(
                        user.getId(),
                        user.getUsername(),
                        user.getEmail(),
                        user.getRole(),
                        user.getCreatedAt()))
                .collect(Collectors.toList());
    }

    public UserResponseDTO updateProfile(
            String currentEmail,
            UpdateUserDTO dto) {

        User user = userRepository
                .findByEmail(currentEmail)
                .orElseThrow();

        if (dto.getUsername() != null &&
                !dto.getUsername().isBlank()) {

            user.setUsername(dto.getUsername());
        }

        if (dto.getEmail() != null &&
                !dto.getEmail().isBlank()) {

            user.setEmail(dto.getEmail());
        }

        if (dto.getPassword() != null &&
                !dto.getPassword().isBlank()) {

            user.setPassword(
                    passwordEncoder.encode(
                            dto.getPassword()));
        }

        User saved = userRepository.save(user);

        return new UserResponseDTO(
                saved.getId(),
                saved.getUsername(),
                saved.getEmail(),
                saved.getRole(),
                saved.getCreatedAt());
    }
}