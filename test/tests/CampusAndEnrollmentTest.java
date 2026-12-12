package tests;

import academic.*;
import org.junit.jupiter.api.Test;
import utilities.InvalidDataException;

import static org.junit.jupiter.api.Assertions.*;

public class CampusAndEnrollmentTest {

    private Student makeStudent(String name, int id, String email) throws InvalidDataException {
        return new Student(name, id, email, null, "CS");
    }

    @Test
    void duplicateIdRejected() throws InvalidDataException {
        Campus campus = new Campus();
        campus.addPerson(makeStudent("Akram", 202400610, "akram@example.com"));

        assertThrows(InvalidDataException.class,
                () -> campus.addPerson(makeStudent("Other", 202400610, "other@example.com")));
    }

    @Test
    void duplicateEmailRejectedIgnoringCase() throws InvalidDataException {
        Campus campus = new Campus();
        campus.addPerson(makeStudent("Akram", 202400610, "akram@example.com"));

        assertThrows(InvalidDataException.class,
                () -> campus.addPerson(makeStudent("Other", 202400611, "AKRAM@EXAMPLE.COM")));
        assertEquals(1, campus.getPersonCount());
    }

    @Test
    void findByIdWorks() throws InvalidDataException {
        Campus campus = new Campus();
        campus.addPerson(makeStudent("Akram", 202400610, "akram@example.com"));

        assertEquals("Akram", campus.findById(202400610).getName());
        assertNull(campus.findById(999999999));
    }

    @Test
    void duplicateEnrollmentRejected() throws InvalidDataException {
        Student student = makeStudent("Akram", 202400610, "akram@example.com");
        Course course = new Course("CS101", "Java");

        student.addEnrollment(new Enrollment(student, course, "Fall 2026", new StandardGradingStrategy()));

        assertThrows(InvalidDataException.class,
                () -> student.addEnrollment(new Enrollment(student, course, "Fall 2026", new StandardGradingStrategy())));
    }

    @Test
    void statusUsesEnrollmentStrategy() throws InvalidDataException {
        Student student = makeStudent("Akram", 202400610, "akram@example.com");
        Course course = new Course("CS101", "Java");

        Enrollment passFail = new Enrollment(student, course, "Fall 2026", new PassFailGradingStrategy(50));
        passFail.setScore(55);
        passFail.markCompleted();
        assertEquals("Completed - Passed", passFail.getStatus());

        Enrollment standard = new Enrollment(student, course, "Fall 2026", new StandardGradingStrategy());
        standard.setScore(55);
        standard.markCompleted();
        assertEquals("Completed - Failed", standard.getStatus());

        Enrollment inProgress = new Enrollment(student, course, "Fall 2026", new StandardGradingStrategy());
        assertEquals("In progress", inProgress.getStatus());
    }

    @Test
    void badScoreAndBadStudentRejected() throws InvalidDataException {
        Student student = makeStudent("Akram", 202400610, "akram@example.com");
        Enrollment enrollment = new Enrollment(student, new Course("CS101", "Java"),
                "Fall 2026", new StandardGradingStrategy());

        assertThrows(InvalidDataException.class, () -> enrollment.setScore(101));
        assertThrows(InvalidDataException.class, () -> makeStudent("Bad", 123, "bad@example.com"));
        assertThrows(InvalidDataException.class, () -> makeStudent("", 202400612, "bad@example.com"));
    }
}
