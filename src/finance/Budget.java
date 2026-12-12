package finance;

import utilities.InvalidDataException;

public class Budget {
    private double monthlyLimit;
    private double totalSpent;
    private String month;
    private int year;

    public Budget(double monthlyLimit, String month, int year) {
        if (monthlyLimit <= 0) {
            throw new IllegalArgumentException("Budget must be greater than 0.");
        }
        if(month==null || month.isBlank()){
            throw new IllegalArgumentException("Month cannot be empty.");
        }
        if(year<=0){
            throw new IllegalArgumentException("Invalid year.");
        }
        this.monthlyLimit = monthlyLimit;
        this.month = month;
        this.year = year;
        this.totalSpent = 0;
    }
    public double getRemainingBudget() {
        return monthlyLimit - totalSpent;
    }
    public void addExpense(Expense expense){
        if(expense == null){
            throw new IllegalArgumentException("Expense cannot be null.");
        }
        totalSpent += expense.getAmount();
    }
    public boolean isOverBudget(){
        return totalSpent >= monthlyLimit;
    }
    public double getMonthlyLimit() {
        return monthlyLimit;
    }
    public double getTotalSpent() {
        return totalSpent;
    }
    public String getMonth() {
        return month;
    }
    public int getYear() {
        return year;
    }
    public void setMonthlyLimit(double monthlyLimit) {
        if (monthlyLimit <= 0) {
            throw new IllegalArgumentException("Budget must be positive.");
        }
        this.monthlyLimit = monthlyLimit;
    }
}
