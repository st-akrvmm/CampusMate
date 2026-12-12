package finance;

import utilities.InvalidDataException;

public class Budget {
    private double monthlyLimit;
    private double totalSpent;
    private String month;
    private int year;

    public Budget(double monthlyLimit, String month, int year) {
        this(monthlyLimit, month, year, 0);
    }

    public Budget(double monthlyLimit, String month, int year, double totalSpent) {
        if (!Double.isFinite(monthlyLimit) || monthlyLimit <= 0) {
            throw new IllegalArgumentException("Budget must be greater than 0.");
        }
        if (month == null || month.isBlank()) {
            throw new IllegalArgumentException("Month cannot be empty.");
        }
        if (year <= 0) {
            throw new IllegalArgumentException("Invalid year.");
        }
        if (!Double.isFinite(totalSpent) || totalSpent < 0) {
            throw new IllegalArgumentException("Total spent cannot be negative.");
        }
        this.monthlyLimit = monthlyLimit;
        this.month = month.trim();
        this.year = year;
        this.totalSpent = totalSpent;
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
        if (!Double.isFinite(monthlyLimit) || monthlyLimit <= 0) {
            throw new IllegalArgumentException("Budget must be positive.");
        }
        this.monthlyLimit = monthlyLimit;
    }
}
