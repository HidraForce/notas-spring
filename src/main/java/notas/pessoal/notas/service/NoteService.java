package notas.pessoal.notas.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import notas.pessoal.notas.DTO.Notes.CreateNoteDTO;
import notas.pessoal.notas.DTO.Notes.NoteResponseDTO;
import notas.pessoal.notas.DTO.Notes.UpdateNoteDTO;
import notas.pessoal.notas.DTO.User.UserResponseDTO;
import notas.pessoal.notas.entity.Note;
import notas.pessoal.notas.entity.User;
import notas.pessoal.notas.exception.NoteNotFoundException;
import notas.pessoal.notas.exception.UnauthorizedException;
import notas.pessoal.notas.repository.NoteRepository;
import notas.pessoal.notas.repository.UserRepository;

@Service
public class NoteService {

    private final NoteRepository noteRepository;
    private final UserRepository userRepository;

    public NoteService(
            NoteRepository noteRepository,
            UserRepository userRepository) {

        this.noteRepository = noteRepository;
        this.userRepository = userRepository;
    }

    public NoteResponseDTO createNote(CreateNoteDTO dto, User user) {

        Note note = new Note();

        note.setTitle(dto.getTitle());
        note.setContent(dto.getContent());
        note.setUser(user);

        Note savedNote = noteRepository.save(note);

        UserResponseDTO userDto = new UserResponseDTO(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                user.getCreatedAt());

        return new NoteResponseDTO(
                savedNote.getId(),
                savedNote.getTitle(),
                savedNote.getContent(),
                savedNote.getCreatedAt(),
                savedNote.getUpdatedAt(),
                userDto);
    }

    public List<NoteResponseDTO> getUserNotes(String email) {

        List<Note> notes = noteRepository.findByUserEmail(email);

        return notes.stream()
                .map(note -> {

                    UserResponseDTO userDto = new UserResponseDTO(
                            note.getUser().getId(),
                            note.getUser().getUsername(),
                            note.getUser().getEmail(),
                            note.getUser().getRole(),
                            note.getUser().getCreatedAt());

                    return new NoteResponseDTO(
                            note.getId(),
                            note.getTitle(),
                            note.getContent(),
                            note.getCreatedAt(),
                            note.getUpdatedAt(),
                            userDto);
                })
                .collect(Collectors.toList());
    }

    public void deleteNote(Long id, String email) {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Note note = noteRepository
                .findById(id)
                .orElseThrow(() ->  new NoteNotFoundException("Note not found"));

        if (!note.getUser().getId().equals(user.getId())) {
            throw new UnauthorizedException(
                    "You are not allowed to delete this note");
        }

        noteRepository.delete(note);
    }


    public NoteResponseDTO updateNote(
        Long noteId,
        UpdateNoteDTO dto,
        String email) {

    User user = userRepository
            .findByEmail(email)
            .orElseThrow();

    Note note = noteRepository
            .findById(noteId)
            .orElseThrow(() ->
                    new NoteNotFoundException(
                            "Note not found"));

    if (!note.getUser().getId()
            .equals(user.getId())) {

        throw new UnauthorizedException(
                "You cannot edit this note");
    }

    note.setTitle(dto.getTitle());
    note.setContent(dto.getContent());

    Note saved = noteRepository.save(note);

    UserResponseDTO userDto =
            new UserResponseDTO(
                    user.getId(),
                    user.getUsername(),
                    user.getEmail(),
                    user.getRole(),
                    user.getCreatedAt());

    return new NoteResponseDTO(
            saved.getId(),
            saved.getTitle(),
            saved.getContent(),
            saved.getCreatedAt(),
            saved.getUpdatedAt(),
            userDto);
}
}