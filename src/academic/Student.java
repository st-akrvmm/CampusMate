package academic;

import java.util.ArrayList;
import java.util.List;

import utilities.InvalidDataException;

public class Student extends Person {
    private List<Course> courseStudy = new ArrayList<>();
    private List<Enrollment> enrollments = new ArrayList<>();
    private AcademicActivity activity;
    private String major;

    // Constructor with custom ID
    public Student(String name, int id, String email, AcademicActivity activity, String major) throws InvalidDataException {
        super(name, id, email);
        this.activity = activity;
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

    public void addCourse(Course c) throws InvalidDataException {
        if (c == null) {
            throw new InvalidDataException("Error! Course cannot be null.");
        }

        for (Course course : courseStudy) {
            if (course.getCode().equalsIgnoreCase(c.getCode())) {
                throw new InvalidDataException("Error! Course already added.");
            }
        }

        courseStudy.add(c);
    }

    public void dropCourse(Course c) {
        courseStudy.remove(c);
    }

    public int getCourseCount() {
        return courseStudy.size();
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courseStudy);
    }

    public void addEnrollment(Enrollment enrollment) throws InvalidDataException {
        if (enrollment == null) {
            throw new InvalidDataException("Error! Enrollment cannot be null.");
        }

        for (Enrollment e : enrollments) {
            if (e.getCourse().getCode().equalsIgnoreCase(enrollment.getCourse().getCode())
                    && e.getSemester().equalsIgnoreCase(enrollment.getSemester())) {
                throw new InvalidDataException("Error! Student already enrolled in this course for this semester.");
            }
        }

        enrollments.add(enrollment);
    }

    public List<Enrollment> getEnrollments() {
        return new ArrayList<>(enrollments);
    }

    public int getEnrollmentCount() {
        return enrollments.size();
    }

    public void getDescription() {
        if (activity != null) {
            System.out.println(activity.getDescription());
        } else {
            System.out.println("No activity assigned.");
        }
    }

    @Override
    public void displaySummary() {
        System.out.println("====== Student Summary ======");
        System.out.println("Name:    " + getName());
        System.out.println("ID:      " + getId());
        System.out.println("Email:   " + getEmail());
        System.out.println("Major:   " + getMajor());
        System.out.println("Courses: " + getCourseCount() + " enrolled");
        System.out.println("=============================");
    }
}
