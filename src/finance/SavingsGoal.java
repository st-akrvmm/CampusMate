package finance;

import utilities.InvalidDataException;

public class SavingsGoal {
    private String goalName;
    private double targetAmount;
    private double savedAmount;

    public SavingsGoal(String goalName, double targetAmount) {
        if(goalName==null || goalName.isBlank()){
            throw new IllegalArgumentException("Goal name cannot be empty");
        }
        if(targetAmount<=0){
            throw new IllegalArgumentException("Target amount must be positive");
        }
        this.goalName = goalName;
        this.targetAmount = targetAmount;
        this.savedAmount = 0;
    }

    public void addSavings(double amount){
        if(amount<=0){
            throw new IllegalArgumentException("Savings amount must be positive");
        }
        savedAmount += amount;
    }
    public double getRemainingAmount(){
        return Math.max(0,targetAmount-savedAmount);
    }
    public boolean isGoalReached(){
        return savedAmount >= targetAmount;
    }
    public String getGoalName(){
        return goalName;
    }
    public double getTargetAmount(){
        return targetAmount;
    }
    public double getSavedAmount() {
        return savedAmount;
    }
    @Override
    public String toString() {
        return "Savings Goal: " + goalName +
                ", Target: " + targetAmount +
                ", Saved: " + savedAmount +
                ", Remaining: " + getRemainingAmount();
    }
}
