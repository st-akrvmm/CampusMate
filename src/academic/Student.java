package academic;

import java.util.ArrayList;
import java.util.List;

import utilities.InvalidDataException;

public class Student extends Person {
    private List<Course> courseStudy = new ArrayList<>();
    private List<Enrollment> enrollments = new ArrayList<>();
    private AcademicActivity activity;
    private String major;

    // Creates a student and sets their major and activity.
    public Student(String name, int id, String email, AcademicActivity activity, String major) throws InvalidDataException {
        super(name, id, email);
        this.activity = activity;
        setMajor(major);
    }

    // Gets the student's major.
    public String getMajor() {
        return major;
    }

    // Sets the major, or uses Undeclared if it is blank.
    public void setMajor(String major) {
        if (major == null || major.trim().isEmpty()) {
            this.major = "Undeclared";
        } else {
            this.major = major.trim();
        }
    }

    // Prints what the student is studying.
    public void study() {
        if (major.equals("Undeclared")) {
            System.out.println(getName() + " is studying general education courses!");
        } else {
            System.out.println(getName() + " is studying " + major + "!");
        }
    }

    // Adds a course unless the student already has it.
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

    // Removes a course from this student's course list.
    public void dropCourse(Course c) {
        courseStudy.remove(c);
    }

    // Counts the student's courses.
    public int getCourseCount() {
        return courseStudy.size();
    }

    // Gets a copy of the student's course list.
    public List<Course> getCourses() {
        return new ArrayList<>(courseStudy);
    }

    // Adds an enrollment unless the same course and semester are already listed.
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

    // Gets a copy of the student's enrollments.
    public List<Enrollment> getEnrollments() {
        return new ArrayList<>(enrollments);
    }

    // Counts the student's enrollments.
    public int getEnrollmentCount() {
        return enrollments.size();
    }

    // Prints the assigned activity, if there is one.
    public void getDescription() {
        if (activity != null) {
            System.out.println(activity.getDescription());
        } else {
            System.out.println("No activity assigned.");
        }
    }

    // Prints the student's main details and course count.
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
