package academic;

public class StandardGradingStrategy implements GradingStrategy{

    // Converts a percentage score to a standard letter grade.
    @Override
    public String getLetterGrade(double score) {
        if (score >= 90) {
            return "A";
        } if (score >= 80) {
            return "B";
        } if (score >= 70) {
            return "C";
        } if (score >= 60) {
            return "D";
        }
        return "F";
    }

    // Checks for a passing score of 60 or higher.
    @Override
    public boolean isPassing(double score){
        if(score >= 60){
            return true;
        }
        return false;
    }

    // Converts the standard letter grade to grade points.
    @Override
    public double getGradePoints(double score){
        if(score >= 90){
            return 4.0;
        }
        if(score >= 80){
            return 3.0;
        }
        if(score >= 70){
            return 2.0;
        }
        if(score >= 60){
            return 1.0;
        }
        return 0.0;
    }

}
