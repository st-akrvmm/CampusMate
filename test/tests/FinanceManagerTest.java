package tests;

import finance.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class FinanceManagerTest {

    @Test
    void totalsAndBalance() throws FinanceException {
        FinanceManager manager = new FinanceManager();
        manager.addIncome(new Income(5000, "Salary", LocalDate.of(2026, 12, 1), "Monthly salary"));
        manager.addExpense(new Expense("Books", 200, ExpenseCategory.EDUCATION, "2026-12-02"));

        assertEquals(5000.0, manager.getTotalIncome(), 0.001);
        assertEquals(200.0, manager.getTotalExpenses(), 0.001);
        assertEquals(4800.0, manager.getBalance(), 0.001);
    }

    @Test
    void expenseKeepsCategory() throws FinanceException {
        Expense expense = new Expense("Bus", 25, ExpenseCategory.TRANSPORT, "2026-12-02");

        assertEquals(ExpenseCategory.TRANSPORT, expense.getCategory());
    }

    @Test
    void budgetTracksSpending() throws FinanceException {
        Budget budget = new Budget(1000, "December", 2026);
        budget.addExpense(new Expense("Books", 200, ExpenseCategory.EDUCATION, "2026-12-02"));

        assertEquals(200.0, budget.getTotalSpent(), 0.001);
        assertEquals(800.0, budget.getRemainingBudget(), 0.001);
        assertFalse(budget.isOverBudget());
    }

    @Test
    void savingsGoalProgress() {
        SavingsGoal goal = new SavingsGoal("Laptop", 10000);
        goal.addSavings(500);

        assertEquals(500.0, goal.getSavedAmount(), 0.001);
        assertEquals(9500.0, goal.getRemainingAmount(), 0.001);
        assertFalse(goal.isGoalReached());
    }

    @Test
    void invalidFinanceDataRejected() {
        FinanceManager manager = new FinanceManager();

        assertThrows(FinanceException.class, () -> manager.addExpense(null));
        assertThrows(IllegalArgumentException.class,
                () -> new Income(0, "Salary", LocalDate.of(2026, 12, 1), "Monthly salary"));
        assertThrows(IllegalArgumentException.class,
                () -> new Expense("Books", 200, null, "2026-12-02"));
    }
}
