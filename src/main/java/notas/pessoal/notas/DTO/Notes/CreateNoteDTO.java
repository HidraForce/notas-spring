package notas.pessoal.notas.DTO.Notes;

import jakarta.validation.constraints.NotBlank;

public class CreateNoteDTO {

    @NotBlank
    private String title;

    @NotBlank
    private String content;

    public CreateNoteDTO() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
