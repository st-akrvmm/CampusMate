package academic;

public class StandardGradingStrategy implements GradingStrategy{

    @Override
    public String getLetterGrade(double score) {
        if (score >= 90) {
            return "A";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 70) {
            return "C";
        } else if (score >= 60) {
            return "D";
        }
        return "F";
    }

    @Override
    public boolean isPassing(double score){
        if(score >= 60){
            return true;
        }
        return false;
    }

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
