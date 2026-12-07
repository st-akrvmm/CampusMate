package academic;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private List<Course> courseStudy = new ArrayList<>();
    private Assignment assignment;
    private String major;

    // Constructor with custom ID
    public Student(String name, int newid, String email, Assignment assignment, String major) throws InvalidDataException {
        super(name, newid, email);
        this.assignment = assignment;
        setMajor(major);
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        if (major == null || major.trim().isEmpty()) {
            this.major = "Undeclared";
        } else {
            this.major = major.trim();
        }
    }

    public void study() {
        if (major.equals("Undeclared")) {
            System.out.println(getName() + " is studying general education courses!");
        } else {
            System.out.println(getName() + " is studying " + major + "!");
        }
    }

    public void addCourse(Course c) {
        if (c != null) {
            courseStudy.add(c);
        }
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
        System.out.println("====== Student Summary ======");
        System.out.println("Name:    " + getName());
        System.out.println("ID:      " + getId());
        System.out.println("Email:   " + getEmail());
        System.out.println("Major:   " + major);
        System.out.println("Courses: " + getCourseCount() + " enrolled");
        System.out.println("=============================");
    }
}
