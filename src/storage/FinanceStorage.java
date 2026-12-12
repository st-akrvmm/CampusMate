package storage;

import finance.Budget;
import finance.Expense;
import finance.ExpenseCategory;
import finance.FinanceException;
import finance.FinanceManager;
import finance.Income;
import finance.SavingsGoal;
import utilities.FileManager;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Saves and restores finance records as CSV files in the data directory. */
public class FinanceStorage {
    private final FileManager fileManager;
    private final String incomeFile;
    private final String expenseFile;
    private final String budgetFile;
    private final String savingsGoalFile;

    public FinanceStorage() {
        this("incomes.csv", "expenses.csv", "budgets.csv", "savings-goals.csv");
    }

    public FinanceStorage(String incomeFile, String expenseFile, String budgetFile,
                          String savingsGoalFile) {
        this.fileManager = new FileManager();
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
        if (finance == null) {
            throw new IllegalArgumentException("Finance manager cannot be null.");
        }

        List<String> incomes = new ArrayList<>();
        for (Income income : finance.getIncomes()) {
            incomes.add(csv(income.getAmount(), income.getSource(), income.getDate(), income.getDescription()));
        }
        fileManager.saveRecords(incomeFile, incomes);

        List<String> expenses = new ArrayList<>();
        for (Expense expense : finance.getExpenses()) {
            expenses.add(csv(expense.getDescription(), expense.getAmount(), expense.getCategory(), expense.getDate()));
        }
        fileManager.saveRecords(expenseFile, expenses);

        List<String> budgets = new ArrayList<>();
        for (Budget budget : finance.getBudgets()) {
            budgets.add(csv(budget.getMonthlyLimit(), budget.getMonth(), budget.getYear(), budget.getTotalSpent()));
        }
        fileManager.saveRecords(budgetFile, budgets);

        List<String> goals = new ArrayList<>();
        for (SavingsGoal goal : finance.getSavingsGoals()) {
            goals.add(csv(goal.getGoalName(), goal.getTargetAmount(), goal.getSavedAmount()));
        }
        fileManager.saveRecords(savingsGoalFile, goals);
    }

    public FinanceManager load() throws IOException {
        FinanceManager finance = new FinanceManager();
        try {
            for (String line : fileManager.loadRecords(incomeFile)) {
                if (line.isBlank()) continue;
                List<String> fields = parseCsv(line);
                requireFields(fields, 4, incomeFile);
                finance.addIncome(new Income(Double.parseDouble(fields.get(0)), fields.get(1),
                        LocalDate.parse(fields.get(2)), fields.get(3)));
            }

            for (String line : fileManager.loadRecords(expenseFile)) {
                if (line.isBlank()) continue;
                List<String> fields = parseCsv(line);
                requireFields(fields, 4, expenseFile);
                try {
                    finance.addExpense(new Expense(fields.get(0), Double.parseDouble(fields.get(1)),
                            ExpenseCategory.valueOf(fields.get(2)), fields.get(3)));
                } catch (FinanceException e) {
                    throw new IOException("Invalid expense record in " + expenseFile, e);
                }
            }

            for (String line : fileManager.loadRecords(budgetFile)) {
                if (line.isBlank()) continue;
                List<String> fields = parseCsv(line);
                requireFields(fields, 4, budgetFile);
                finance.addBudget(new Budget(Double.parseDouble(fields.get(0)), fields.get(1),
                        Integer.parseInt(fields.get(2)), Double.parseDouble(fields.get(3))));
            }

            for (String line : fileManager.loadRecords(savingsGoalFile)) {
                if (line.isBlank()) continue;
                List<String> fields = parseCsv(line);
                requireFields(fields, 3, savingsGoalFile);
                finance.addSavingsGoal(new SavingsGoal(fields.get(0), Double.parseDouble(fields.get(1)),
                        Double.parseDouble(fields.get(2))));
            }
        } catch (IllegalArgumentException e) {
            throw new IOException("Finance data contains an invalid value.", e);
        }
        return finance;
    }

    private String csv(Object... values) {
        List<String> fields = new ArrayList<>();
        for (Object value : values) {
            String text = String.valueOf(value).replace("\"", "\"\"");
            fields.add("\"" + text + "\"");
        }
        return String.join(",", fields);
    }

    private List<String> parseCsv(String line) throws IOException {
        List<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean quoted = false;
        for (int i = 0; i < line.length(); i++) {
            char current = line.charAt(i);
            if (current == '"') {
                if (quoted && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    field.append('"');
                    i++;
                } else {
                    quoted = !quoted;
                }
            } else if (current == ',' && !quoted) {
                fields.add(field.toString());
                field.setLength(0);
            } else {
                field.append(current);
            }
        }
        if (quoted) throw new IOException("Unclosed quoted field in finance CSV.");
        fields.add(field.toString());
        return fields;
    }

    private void requireFields(List<String> fields, int expected, String fileName) throws IOException {
        if (fields.size() != expected) {
            throw new IOException("Invalid record in " + fileName + ": expected " + expected + " fields.");
        }
    }
}
