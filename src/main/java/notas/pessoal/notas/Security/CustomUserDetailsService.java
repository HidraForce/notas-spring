package notas.pessoal.notas.Security;

import java.util.Locale;

import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import notas.pessoal.notas.entity.User;
import notas.pessoal.notas.repository.UserRepository;

@Service
public class CustomUserDetailsService
        implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(
            UserRepository userRepository) {

        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(
            String email)
            throws UsernameNotFoundException {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "User not found"));

        String normalizedRole = user.getRole() == null
                ? "USER"
                : user.getRole().trim().toUpperCase(Locale.ROOT);

        return org.springframework.security.core.userdetails.User
                .builder()
                .username(user.getEmail())
                .password(user.getPassword())
                .authorities("ROLE_" + normalizedRole)
                .build();
    }
}