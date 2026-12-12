package academic;

import utilities.InvalidDataException;

public class PassFailGradingStrategy implements GradingStrategy{
    private int passingThreshold;

    public PassFailGradingStrategy(int passingThreshold) throws InvalidDataException {
        if(passingThreshold < 0 || passingThreshold > 100) throw new InvalidDataException("Error! Passing Threshold needs to be between 0 and 100");
        this.passingThreshold = passingThreshold;
    }

    public int getPassingThreshold() {
        return passingThreshold;
    }

    @Override
    public String getLetterGrade(double score){
        if(score >= passingThreshold){
            return "P";
        }
        return "F";
    }

    @Override
    public boolean isPassing(double score){
        if(score >= passingThreshold){
            return true;
        }
        return false;
    }

    @Override
    public double getGradePoints(double score){
        if(score >= passingThreshold){
            return 4.0;
        }
        return 0.0;
    }
}