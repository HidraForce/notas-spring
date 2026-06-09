package notas.pessoal.notas.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import notas.pessoal.notas.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    Optional<User> findByUsername(String username);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);
}