package academic;

public class Course {
    private String code;
    private String title;

    public Course(String code, String title) throws InvalidDataException {
        setCode(code);
        setTitle(title);
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setCode(String code) throws InvalidDataException {
        if (code == null || code.trim().isEmpty()) {
            throw new InvalidDataException("Course code cannot be empty");
        }
        this.code = code.trim();
    }

    public void setTitle(String title) throws InvalidDataException {
        if (title == null || title.trim().isEmpty()) {
            throw new InvalidDataException("Course title cannot be empty");
        }
        this.title = title.trim();
    }

    @Override
    public String toString() {
        return code + " - " + title;
    }
}