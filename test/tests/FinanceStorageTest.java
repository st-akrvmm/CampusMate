package tests;

import finance.*;
import org.junit.jupiter.api.Test;
import storage.FinanceStorage;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class FinanceStorageTest {
    @Test
    void savesAndLoadsFinanceRecords() throws Exception {
        String incomeFile = "test-incomes.csv";
        String expenseFile = "test-expenses.csv";
        String budgetFile = "test-budgets.csv";
        String goalsFile = "test-savings-goals.csv";
        FinanceStorage storage = new FinanceStorage(incomeFile, expenseFile, budgetFile, goalsFile);

        try {
            FinanceManager original = new FinanceManager();
            original.addIncome(new Income(5000, "Part-time work", LocalDate.of(2026, 12, 12), "December pay"));
            original.addExpense(new Expense("Books and supplies", 150, ExpenseCategory.EDUCATION, "2026-12-12"));
            Budget budget = new Budget(1000, "December", 2026);
            budget.addExpense(new Expense("Lunch", 150, ExpenseCategory.FOOD, "2026-12-12"));
            original.addBudget(budget);
            SavingsGoal goal = new SavingsGoal("Laptop", 10000);
            goal.addSavings(750);
            original.addSavingsGoal(goal);

            storage.save(original);
            FinanceManager loaded = storage.load();

            assertEquals("Part-time work", loaded.getIncomes().get(0).getSource());
            assertEquals("Books and supplies", loaded.getExpenses().get(0).getDescription());
            assertEquals(150, loaded.getBudgets().get(0).getTotalSpent(), 0.001);
            assertEquals(750, loaded.getSavingsGoals().get(0).getSavedAmount(), 0.001);
        } finally {
            Files.deleteIfExists(Path.of("data", incomeFile));
            Files.deleteIfExists(Path.of("data", expenseFile));
            Files.deleteIfExists(Path.of("data", budgetFile));
            Files.deleteIfExists(Path.of("data", goalsFile));
        }
    }
}
