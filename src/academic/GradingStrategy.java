package academic;

public interface GradingStrategy {

    // Converts a score to the strategy's letter grade.
    String getLetterGrade(double score);

    // Checks whether a score passes under this strategy.
    boolean isPassing(double score);

    // Converts a score to grade points under this strategy.
    double getGradePoints(double score);

}
