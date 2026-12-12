package service;

import academic.*;
import utilities.InvalidDataException;

import java.util.ArrayList;
import java.util.List;

public class AcademicService {
    private static final int MAX_COURSES_PER_SEMESTER = 5;

    public double calculateGPA(Student student) throws InvalidDataException {
        if (student == null) throw new InvalidDataException("Error! Student cannot be empty");

        double total = 0.0;
        int count = 0;

        for (Enrollment e : student.getEnrollments()) {
            if (e.isCompleted()) {
                total += e.getGradePoints();
                count++;
            }
        }
        return count == 0 ? 0.0 : total / count;
    }

    public Enrollment enrollStudent(Student student, Course course, String semester,
                                    GradingStrategy strategy) throws InvalidDataException {
        if (student == null || course == null || strategy == null) {
            throw new InvalidDataException("Error! Student, course and strategy cannot be null.");
        }

        int count = 0;
        for (Enrollment e : student.getEnrollments()) {
            if (e.getSemester().equalsIgnoreCase(semester)) {
                count++;
            }
        }

        if (count >= MAX_COURSES_PER_SEMESTER) {
            throw new InvalidDataException("Error! Semester course limit reached.");
        }

        Enrollment enrollment = new Enrollment(student, course, semester, strategy);
        student.addEnrollment(enrollment);
        return enrollment;
    }

    public List<Student> getAtRiskStudents(Campus campus) throws InvalidDataException {
        if (campus == null) {
            throw new InvalidDataException("Error! Campus cannot be null.");
        }

        List<Student> result = new ArrayList<>();

        for (Person person : campus.getAllPeople()) {
            if (person instanceof Student) {
                Student student = (Student) person;
                int completedCount = 0;
                boolean hasFailed = false;

                for (Enrollment e : student.getEnrollments()) {
                    if (e.isCompleted()) {
                        completedCount++;
                        if (!e.getGradingStrategy().isPassing(e.getScore())) {
                            hasFailed = true;
                        }
                    }
                }

                if (hasFailed || (completedCount > 0 && calculateGPA(student) < 2.0)) {
                    result.add(student);
                }
            }
        }

        return result;
    }
}
