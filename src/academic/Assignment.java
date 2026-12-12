package academic;

import utilities.InvalidDataException;

public class Assignment extends AcademicActivity {

    // Creates an assignment with the shared activity details.
    public Assignment(String title, String courseName, String dueDate, double weight)
            throws InvalidDataException {
        super(title, courseName, dueDate, weight);
    }

    // Builds a description for this assignment.
    public String getAssignmentDescription() {
        return "Assignment: " + getTitle() + " (" + getCourseName() + "), due " + getDueDate();
    }

    // Returns the assignment description.
    @Override
    public String getDescription() {
        return getAssignmentDescription();
    }
}
