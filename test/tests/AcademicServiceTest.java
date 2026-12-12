package tests;

import academic.*;
import org.junit.jupiter.api.Test;
import service.AcademicService;
import utilities.InvalidDataException;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class AcademicServiceTest {
    private AcademicService service = new AcademicService();

    private Student makeStudent(String name, int id) throws InvalidDataException {
        return new Student(name, id, name.toLowerCase() + "@example.com", null, "CS");
    }

    private Enrollment completedEnrollment(Student student, String code, double score,
                                             GradingStrategy strategy) throws InvalidDataException {
        Enrollment e = new Enrollment(student, new Course(code, code), "Fall 2026", strategy);
        e.setScore(score);
        e.markCompleted();
        return e;
    }

    @Test
    void gpaCountsCompletedOnly() throws InvalidDataException {
        Student student = makeStudent("Akram", 202400610);
        student.addEnrollment(completedEnrollment(student, "CHEM101", 85, new PassFailGradingStrategy(50)));
        student.addEnrollment(new Enrollment(student, new Course("CS101", "Java"), "Fall 2026",
                new StandardGradingStrategy()));

        assertEquals(4.0, service.calculateGPA(student), 0.001);
    }

    @Test
    void gpaAveragesCompletedEnrollments() throws InvalidDataException {
        Student student = makeStudent("Akram", 202400610);
        student.addEnrollment(completedEnrollment(student, "CHEM101", 85, new PassFailGradingStrategy(50)));
        student.addEnrollment(completedEnrollment(student, "CS101", 75, new StandardGradingStrategy()));

        // 4.0 and 2.0 points, average is 3.0
        assertEquals(3.0, service.calculateGPA(student), 0.001);
    }

    @Test
    void gpaZeroWhenNothingCompleted() throws InvalidDataException {
        Student student = makeStudent("Akram", 202400610);

        assertEquals(0.0, service.calculateGPA(student), 0.001);
        assertThrows(InvalidDataException.class, () -> service.calculateGPA(null));
    }

    @Test
    void semesterLimitReachedAtSixthCourse() throws InvalidDataException {
        Student student = makeStudent("Akram", 202400610);

        for (int i = 1; i <= 5; i++) {
            service.enrollStudent(student, new Course("C10" + i, "Course " + i),
                    "Fall 2026", new StandardGradingStrategy());
        }
        assertEquals(5, student.getEnrollmentCount());

        assertThrows(InvalidDataException.class,
                () -> service.enrollStudent(student, new Course("C106", "Course 6"),
                        "Fall 2026", new StandardGradingStrategy()));
    }

    @Test
    void atRiskFindsFailedStudentOnly() throws InvalidDataException {
        Campus campus = new Campus();

        Student failing = makeStudent("Failing", 202400001);
        failing.addEnrollment(completedEnrollment(failing, "MATH101", 50, new StandardGradingStrategy()));

        Student passing = makeStudent("Passing", 202400002);
        passing.addEnrollment(completedEnrollment(passing, "MATH101", 85, new StandardGradingStrategy()));

        Student noEnrollments = makeStudent("Empty", 202400003);

        campus.addPerson(failing);
        campus.addPerson(passing);
        campus.addPerson(noEnrollments);

        List<Student> atRisk = service.getAtRiskStudents(campus);

        assertEquals(1, atRisk.size());
        assertEquals("Failing", atRisk.get(0).getName());
    }

    @Test
    void atRiskFindsLowGpaStudent() throws InvalidDataException {
        Campus campus = new Campus();

        Student low = makeStudent("Low", 202400004);
        // 65 is passing under Standard, but only 1.0 point, GPA below 2.0
        low.addEnrollment(completedEnrollment(low, "MATH101", 65, new StandardGradingStrategy()));
        campus.addPerson(low);

        assertEquals(1, service.getAtRiskStudents(campus).size());
    }
}
