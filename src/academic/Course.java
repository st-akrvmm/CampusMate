package academic;

import utilities.InvalidDataException;

public class Course {
    private String code;
    private String title;

    // Creates a course after checking its code and title.
    public Course(String code, String title) throws InvalidDataException {
        if (code == null || code.trim().isEmpty()
                || title == null || title.trim().isEmpty()) {
            throw new InvalidDataException("Course code and title cannot be empty");
        }
        this.code = code.trim();
        this.title = title.trim();
    }

    // Gets the course code.
    public String getCode() {
        return code;
    }

    // Gets the course title.
    public String getTitle() {
        return title;
    }

    // Shows the course code and title together.
    @Override
    public String toString() {
        return code + " - " + title;
    }
}
