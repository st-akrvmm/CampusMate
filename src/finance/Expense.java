package finance;

public class Expense {
    private String description;
    private double amount;
    private ExpenseCategory category;
    private String date;

    public Expense(String description, double amount, ExpenseCategory expenseCategory, String date) {
        if (description == null || description.trim().isEmpty()) {throw new IllegalArgumentException("Description cannot be empty.");
        }
        if (amount <= 0) {throw new IllegalArgumentException("Amount cannot be negative.");}
        if (expenseCategory == null) {throw new IllegalArgumentException("Category cannot be null.");}
        this.description = description;
        this.amount = amount;
        this.category = expenseCategory;
        this.date = date;
    }
    public String getDescription() {
        return description;
    }
    public double getAmount() {
        return amount;
    }
    public ExpenseCategory getCategory() {
        return category;
    }
    public String getDate() {
        return date;
    }
    public void setDescription(String description) {
        if (description == null || description.trim().isEmpty()) {throw new IllegalArgumentException("Description cannot be empty.");}
        this.description = description;
    }
    public void setAmount(double amount) {
        if (amount <= 0) {throw new IllegalArgumentException("Amount cannot be negative.");}
        this.amount = amount;
    }
}
