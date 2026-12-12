package storage;

import finance.*;
import utilities.FileManager;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Saves finance records to CSV files in data/.
public class FinanceStorage {
    private FileManager fileManager = new FileManager();
    private String incomeFile;
    private String expenseFile;
    private String budgetFile;
    private String savingsGoalFile;

    public FinanceStorage() {
        this("incomes.csv", "expenses.csv", "budgets.csv", "savings-goals.csv");
    }

    public FinanceStorage(String incomeFile, String expenseFile, String budgetFile,
                          String savingsGoalFile) {
        this.incomeFile = incomeFile;
        this.expenseFile = expenseFile;
        this.budgetFile = budgetFile;
        this.savingsGoalFile = savingsGoalFile;
    }

    public boolean hasSavedData() {
        return fileManager.fileExists(incomeFile) || fileManager.fileExists(expenseFile)
                || fileManager.fileExists(budgetFile) || fileManager.fileExists(savingsGoalFile);
    }

    public void save(FinanceManager finance) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Income income : finance.getIncomes()) {
            lines.add(income.getAmount() + "," + clean(income.getSource()) + ","
                    + income.getDate() + "," + clean(income.getDescription()));
        }
        fileManager.saveRecords(incomeFile, lines);

        lines.clear();
        for (Expense expense : finance.getExpenses()) {
            lines.add(clean(expense.getDescription()) + "," + expense.getAmount() + ","
                    + expense.getCategory() + "," + clean(expense.getDate()));
        }
        fileManager.saveRecords(expenseFile, lines);

        lines.clear();
        for (Budget budget : finance.getBudgets()) {
            lines.add(budget.getMonthlyLimit() + "," + clean(budget.getMonth()) + ","
                    + budget.getYear() + "," + budget.getTotalSpent());
        }
        fileManager.saveRecords(budgetFile, lines);

        lines.clear();
        for (SavingsGoal goal : finance.getSavingsGoals()) {
            lines.add(clean(goal.getGoalName()) + "," + goal.getTargetAmount() + ","
                    + goal.getSavedAmount());
        }
        fileManager.saveRecords(savingsGoalFile, lines);
    }

    public FinanceManager load() throws IOException {
        FinanceManager finance = new FinanceManager();
        try {
            for (String line : fileManager.loadRecords(incomeFile)) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split(",", -1);
                requireFields(p, 4, incomeFile);
                finance.addIncome(new Income(Double.parseDouble(p[0]), p[1],
                        LocalDate.parse(p[2]), p[3]));
            }

            for (String line : fileManager.loadRecords(expenseFile)) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split(",", -1);
                requireFields(p, 4, expenseFile);
                finance.addExpense(new Expense(p[0], Double.parseDouble(p[1]),
                        ExpenseCategory.valueOf(p[2]), p[3]));
            }

            for (String line : fileManager.loadRecords(budgetFile)) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split(",", -1);
                requireFields(p, 4, budgetFile);
                finance.addBudget(new Budget(Double.parseDouble(p[0]), p[1],
                        Integer.parseInt(p[2]), Double.parseDouble(p[3])));
            }

            for (String line : fileManager.loadRecords(savingsGoalFile)) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split(",", -1);
                requireFields(p, 3, savingsGoalFile);
                finance.addSavingsGoal(new SavingsGoal(p[0], Double.parseDouble(p[1]),
                        Double.parseDouble(p[2])));
            }
        } catch (IllegalArgumentException | FinanceException e) {
            throw new IOException("Finance data contains an invalid value.", e);
        }
        return finance;
    }

    private String clean(String text) {
        return text.replace(",", " ");
    }

    private void requireFields(String[] fields, int expected, String fileName) throws IOException {
        if (fields.length != expected) {
            throw new IOException("Invalid record in " + fileName);
        }
    }
}
