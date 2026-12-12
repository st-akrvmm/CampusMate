package tests;

import academic.*;
import org.junit.jupiter.api.Test;
import storage.CampusStorage;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class CampusStorageTest {

    @Test
    void saveAndLoadRoundTrip() throws Exception {
        Campus campus = new Campus();
        Student student = new Student("Nina", 202400999, "nina@example.com", null, "CS");
        campus.addPerson(student);

        Enrollment enrollment = new Enrollment(student, new Course("CS101", "Java"),
                "Fall 2026", new PassFailGradingStrategy(50));
        enrollment.setScore(85);
        enrollment.markCompleted();
        student.addEnrollment(enrollment);

        CampusStorage storage = new CampusStorage("test-campus.csv");
        storage.save(campus);

        try {
            Campus loaded = storage.load();
            Person person = loaded.findById(202400999);

            assertNotNull(person);
            assertEquals("Nina", person.getName());
            assertEquals(1, loaded.getPersonCount());

            Student loadedStudent = (Student) person;
            assertEquals(1, loadedStudent.getEnrollmentCount());
            assertEquals("Completed - Passed", loadedStudent.getEnrollments().get(0).getStatus());
            assertEquals(4.0, loadedStudent.getEnrollments().get(0).getGradePoints(), 0.001);
        } finally {
            Files.deleteIfExists(Path.of("data", "test-campus.csv"));
        }
    }
}
