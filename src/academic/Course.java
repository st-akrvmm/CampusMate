package academic;

import utilities.InvalidDataException;

public class Course {
    private String code;
    private String title;

    public Course(String code, String title) throws InvalidDataException {
        if (code == null || code.trim().isEmpty()
                || title == null || title.trim().isEmpty()) {
            throw new InvalidDataException("Course code and title cannot be empty");
        }
        this.code = code.trim();
        this.title = title.trim();
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return code + " - " + title;
    }
}