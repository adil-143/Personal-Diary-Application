import java.time.LocalDate;

public class DiaryEntry {
    private LocalDate date;
    private String content;

    public DiaryEntry(LocalDate date, String content) {
        this.date = date;
        this.content = content;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getContent() {
        return content;
    }

    @Override
    public String toString() {
        return date + " :: " + content;
    }
}
