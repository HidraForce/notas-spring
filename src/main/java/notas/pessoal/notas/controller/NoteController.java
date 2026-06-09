package notas.pessoal.notas.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import notas.pessoal.notas.DTO.Notes.CreateNoteDTO;
import notas.pessoal.notas.DTO.Notes.NoteResponseDTO;
import notas.pessoal.notas.DTO.Notes.UpdateNoteDTO;
import notas.pessoal.notas.entity.User;
import notas.pessoal.notas.repository.UserRepository;
import notas.pessoal.notas.service.NoteService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@RestController
@RequestMapping("/notes")
public class NoteController {

    private final NoteService noteService;
    private final UserRepository userRepository;

    public NoteController(NoteService noteService, UserRepository userRepository) {
        this.noteService = noteService;
        this.userRepository = userRepository;
    }

    @PostMapping
    public NoteResponseDTO createNote(@Valid @RequestBody CreateNoteDTO dto) {

        System.out.println("Controller reached");

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User user = userRepository
                .findByEmail(email)
                .orElseThrow();

        return noteService.createNote(dto, user);
    }

    @GetMapping("/user")
    public List<NoteResponseDTO> getUserNotes() {

        Authentication auth = SecurityContextHolder.getContext()
                .getAuthentication();

        String email = auth.getName();

        return noteService.getUserNotes(email);
    }

    @DeleteMapping("/{id}")
    public void deleteNote(@PathVariable Long id) {

        Authentication auth = SecurityContextHolder
                .getContext()
                .getAuthentication();

        String email = auth.getName();

        noteService.deleteNote(id, email);
    }

    @PutMapping("/{id}")
    public NoteResponseDTO updateNote(
            @PathVariable Long id,
            @RequestBody UpdateNoteDTO dto) {

        Authentication auth = SecurityContextHolder.getContext()
                .getAuthentication();

        return noteService.updateNote(
                id,
                dto,
                auth.getName());
    }
}