package academic;

import utilities.InvalidDataException;

public class Assignment extends AcademicActivity {

    public Assignment(String title, String courseName, String dueDate, double weight)
            throws InvalidDataException {
        super(title, courseName, dueDate, weight);
    }

    public String getAssignmentDescription() {
        return "Assignment: " + getTitle() + " (" + getCourseName() + "), due " + getDueDate();
    }

    @Override
    public String getDescription() {
        return getAssignmentDescription();
    }
}
