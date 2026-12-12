package academic;

import utilities.InvalidDataException;

public class PassFailGradingStrategy implements GradingStrategy{
    private int passingThreshold;

    // Creates pass/fail rules with the required passing score.
    public PassFailGradingStrategy(int passingThreshold) throws InvalidDataException {
        if(passingThreshold < 0 || passingThreshold > 100) throw new InvalidDataException("Error! Passing Threshold needs to be between 0 and 100");
        this.passingThreshold = passingThreshold;
    }

    // Gets the score needed to pass.
    public int getPassingThreshold() {
        return passingThreshold;
    }

    // Returns P or F for the given score.
    @Override
    public String getLetterGrade(double score){
        if(score >= passingThreshold){
            return "P";
        }
        return "F";
    }

    // Checks whether the score meets the passing threshold.
    @Override
    public boolean isPassing(double score){
        if(score >= passingThreshold){
            return true;
        }
        return false;
    }

    // Returns four points for a pass and zero for a fail.
    @Override
    public double getGradePoints(double score){
        if(score >= passingThreshold){
            return 4.0;
        }
        return 0.0;
    }
}
