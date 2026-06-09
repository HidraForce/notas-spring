package notas.pessoal.notas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import notas.pessoal.notas.entity.Note;
import notas.pessoal.notas.entity.User;

public interface NoteRepository extends JpaRepository<Note, Long> {

    List<Note> findByUser(User user);

    List<Note> findByUserId(Long userId);

    List<Note> findByTitleContainingIgnoreCase(String title);

    List<Note> findByUserEmail(String email);
}