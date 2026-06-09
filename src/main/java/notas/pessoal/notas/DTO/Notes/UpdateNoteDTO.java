package notas.pessoal.notas.DTO.Notes;

public class UpdateNoteDTO {

    private String title;
    private String content;

    public UpdateNoteDTO() {}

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