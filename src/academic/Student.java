package academic;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private List<Course> courseStudy = new ArrayList<>();
    private Assignment assignment;

    // Constructor with custom ID
    public Student(String name, int newid, String email, Assignment assignment) throws InvalidDataException {
        super(name, newid, email);
        this.assignment = assignment;
    }

    // Overloaded constructor using Person's default ID
    public Student(String name, String email, Assignment assignment) throws InvalidDataException {
        super(name, email);
        this.assignment = assignment;
    }

    public void study() {
        System.out.println(getName() + " is studying!");
    }

    public void addCourse(Course c) {
        courseStudy.add(c);
    }

    public void dropCourse(Course c) {
        courseStudy.remove(c);
    }

    public int getCourseCount() {
        return courseStudy.size();
    }

    public void getDescription() {
        if (assignment != null) {
            assignment.getDescription();
        } else {
            System.out.println("No assignment assigned.");
        }
    }

    @Override
    public void displaySummary() {
        System.out.println("--- Student ---");
        System.out.println("Name:  " + getName());
        System.out.println("ID:    " + getId());
        System.out.println("Email: " + getEmail());
    }
}
