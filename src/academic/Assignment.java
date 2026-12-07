package academic;

public class Assignment extends AcademicActivity { ;

    public Assignment(String title, String courseName, String dueDate, double weight)
            throws InvalidDataException {
        super(title, courseName, dueDate, weight);
    }

    @Override
    public String getDescription(){
        return "Assignment: " + getTitle() + " (" + getCourseName() + "), due " + getDueDate();
    }
}