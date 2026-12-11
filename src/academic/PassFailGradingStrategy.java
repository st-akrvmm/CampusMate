package academic;

public class PassFailGradingStrategy implements GradingStrategy{
    private int passingThreshold;

    public void passFailGradingStrategy(int passingThreshold){
        this.passingThreshold = passingThreshold;
    }

    Public String getLetterGrade(int passingThreshold){
        if(passingThreshold >= 60){
            return "Passed - P";
        }
        return "Failed - F";
    }



    boolean isPassing(double score){

    }
    double getGradePoints(double score)
}
