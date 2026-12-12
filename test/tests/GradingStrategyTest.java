package tests;

import academic.PassFailGradingStrategy;
import academic.StandardGradingStrategy;
import org.junit.jupiter.api.Test;
import utilities.InvalidDataException;

import static org.junit.jupiter.api.Assertions.*;

public class GradingStrategyTest {

    @Test
    void standardLetterGrades() {
        StandardGradingStrategy s = new StandardGradingStrategy();

        assertEquals("A", s.getLetterGrade(95));
        assertEquals("B", s.getLetterGrade(85));
        assertEquals("C", s.getLetterGrade(75));
        assertEquals("D", s.getLetterGrade(65));
        assertEquals("F", s.getLetterGrade(50));
    }

    @Test
    void standardPassingAndPoints() {
        StandardGradingStrategy s = new StandardGradingStrategy();

        assertTrue(s.isPassing(60));
        assertFalse(s.isPassing(59));

        assertEquals(4.0, s.getGradePoints(90), 0.001);
        assertEquals(3.0, s.getGradePoints(85), 0.001);
        assertEquals(2.0, s.getGradePoints(75), 0.001);
        assertEquals(1.0, s.getGradePoints(65), 0.001);
        assertEquals(0.0, s.getGradePoints(50), 0.001);
    }

    @Test
    void passFailUsesOwnThreshold() throws InvalidDataException {
        PassFailGradingStrategy p = new PassFailGradingStrategy(50);

        assertEquals("P", p.getLetterGrade(55));
        assertEquals("F", p.getLetterGrade(45));
        assertTrue(p.isPassing(55));
        assertFalse(p.isPassing(45));
        assertEquals(4.0, p.getGradePoints(55), 0.001);
        assertEquals(0.0, p.getGradePoints(45), 0.001);
    }

    @Test
    void passFailRejectsBadThreshold() {
        assertThrows(InvalidDataException.class, () -> new PassFailGradingStrategy(101));
        assertThrows(InvalidDataException.class, () -> new PassFailGradingStrategy(-1));
    }
}
