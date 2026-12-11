package academic;

public interface GradingStrategy {

    String getLetterGrade(double score);
    boolean isPassing(double score);
    double getGradePoints(double score);

}
