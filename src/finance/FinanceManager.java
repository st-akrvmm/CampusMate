package finance;

import java.util.ArrayList;
import java.util.List;

public class FinanceManager {
    private List<Expense>expenses;
    private List<Income>incomes;
    private List<Budget>budgets;
    private List<SavingsGoal>savingsGoals;

    public FinanceManager(){
        expenses = new ArrayList<>();
        incomes = new ArrayList<>();
        budgets = new ArrayList<>();
        savingsGoals = new ArrayList<>();
    }
    public void addExpense(Expense expense) throws FinanceException{
        if(expense==null){
            throw new FinanceException("Expense cannot be null");
        }
        expenses.add(expense);
    }
    public void addIncome(Income income){
        if(income==null){
            throw new IllegalArgumentException("Income cannot be null");
        }
        incomes.add(income);
    }
    public void addBudget(Budget budget){
        if(budget==null){
            throw new IllegalArgumentException("Budget cannot be null");
        }
        budgets.add(budget);
    }
    public void addSavingsGoal(SavingsGoal savingsGoal){
        if(savingsGoal==null){
            throw new IllegalArgumentException("SavingsGoal cannot be null");
        }
        savingsGoals.add(savingsGoal);
    }
    public double getTotalExpenses(){
        double total=0;
        for(Expense expense:expenses){
            total+=expense.getAmount();
        }
        return total;
    }
    public double getTotalIncome(){
        double total=0;
        for(Income income:incomes){
            total+=income.getAmount();
        }
        return total;
    }
    public double getBalance(){
        return getTotalIncome()-getTotalExpenses();
    }

    public List<Expense> getExpenses() {
        return new ArrayList<>(expenses);
    }
    public List<Income> getIncomes() {
        return new ArrayList<>(incomes);
    }
    public List<Budget> getBudgets() {
        return new ArrayList<>(budgets);
    }
    public List<SavingsGoal> getSavingsGoals() {
        return new ArrayList<>(savingsGoals);
    }
}
