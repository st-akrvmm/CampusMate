package academic;

import utilities.InvalidDataException;

public class PassFailGradingStrategy implements GradingStrategy{
    private int passingThreshold;

    public PassFailGradingStrategy(int passingThreshold) throws InvalidDataException {
        if(passingThreshold < 0 || passingThreshold > 100) throw new InvalidDataException("Error! Passing Threshold needs to be between 0 and 100");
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