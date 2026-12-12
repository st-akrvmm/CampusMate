package finance;

import storage.FinanceStorage;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class FinanceApp {
    public static void main(String[] args) {
        FinanceStorage storage = new FinanceStorage();
        FinanceManager finance;
        try {
            finance = storage.hasSavedData() ? storage.load() : new FinanceManager();
        } catch (IOException e) {
            System.out.println("Could not load finance data: " + e.getMessage());
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("--- CampusMate finance ---");
                System.out.println("1) Add income");
                System.out.println("2) Add expense");
                System.out.println("3) Add budget");
                System.out.println("4) Add savings goal");
                System.out.println("5) Add savings");
                System.out.println("6) Show summary");
                System.out.println("0) Save and exit");
                System.out.print("Choose an option: ");

                if (!scanner.hasNextLine()) {
                    save(storage, finance);
                    return;
                }

                String choice = scanner.nextLine().trim();
                try {
                    switch (choice) {
                        case "1": addIncome(scanner, finance); break;
                        case "2": addExpense(scanner, finance); break;
                        case "3": addBudget(scanner, finance); break;
                        case "4": addSavingsGoal(scanner, finance); break;
                        case "5": addSavings(scanner, finance); break;
                        case "6": showSummary(finance); break;
                        case "0": save(storage, finance); return;
                        default: System.out.println("Choose a number from the menu.");
                    }
                } catch (DateTimeParseException e) {
                    System.out.println("Use yyyy-mm-dd for the date.");
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage() == null ? "Invalid input." : e.getMessage());
                } catch (FinanceException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    private static void addIncome(Scanner scanner, FinanceManager finance) {
        double amount = number(scanner, "Amount: ");
        System.out.print("Source: ");
        String source = scanner.nextLine().trim();
        LocalDate date = date(scanner);
        System.out.print("Description: ");
        finance.addIncome(new Income(amount, source, date, scanner.nextLine().trim()));
        System.out.println("Income added.");
    }

    private static void addExpense(Scanner scanner, FinanceManager finance) throws FinanceException {
        System.out.print("Description: ");
        String description = scanner.nextLine().trim();
        double amount = number(scanner, "Amount: ");
        System.out.print("Category (FOOD, TRANSPORT, SHOPPING, ENTERTAINMENT, EDUCATION, OTHER): ");
        ExpenseCategory category = ExpenseCategory.valueOf(scanner.nextLine().trim().toUpperCase());
        System.out.print("Date: ");
        String date = scanner.nextLine().trim();
        Expense expense = new Expense(description, amount, category, date);

        List<Budget> budgets = finance.getBudgets();
        if (!budgets.isEmpty()) {
            for (int i = 0; i < budgets.size(); i++) {
                Budget budget = budgets.get(i);
                System.out.println((i + 1) + ") " + budget.getMonth() + " " + budget.getYear());
            }
            int selected = integer(scanner, "Budget number, or 0 for none: ");
            if (selected < 0 || selected > budgets.size()) {
                throw new IllegalArgumentException("Choose a listed budget or 0.");
            }
            if (selected > 0) budgets.get(selected - 1).addExpense(expense);
        }
        finance.addExpense(expense);
        System.out.println("Expense added.");
    }

    private static void addBudget(Scanner scanner, FinanceManager finance) {
        double limit = number(scanner, "Monthly limit: ");
        System.out.print("Month: ");
        String month = scanner.nextLine().trim();
        int year = integer(scanner, "Year: ");
        finance.addBudget(new Budget(limit, month, year));
        System.out.println("Budget added.");
    }

    private static void addSavingsGoal(Scanner scanner, FinanceManager finance) {
        System.out.print("Goal name: ");
        String name = scanner.nextLine().trim();
        double target = number(scanner, "Target amount: ");
        finance.addSavingsGoal(new SavingsGoal(name, target));
        System.out.println("Savings goal added.");
    }

    private static void addSavings(Scanner scanner, FinanceManager finance) {
        List<SavingsGoal> goals = finance.getSavingsGoals();
        if (goals.isEmpty()) throw new IllegalArgumentException("Add a savings goal first.");
        for (int i = 0; i < goals.size(); i++) {
            System.out.println((i + 1) + ") " + goals.get(i));
        }
        int selected = integer(scanner, "Goal number: ");
        if (selected < 1 || selected > goals.size()) {
            throw new IllegalArgumentException("Choose a listed goal.");
        }
        goals.get(selected - 1).addSavings(number(scanner, "Amount to save: "));
    }

    private static void showSummary(FinanceManager finance) {
        System.out.println("Income: " + finance.getTotalIncome());
        System.out.println("Expenses: " + finance.getTotalExpenses());
        System.out.println("Balance: " + finance.getBalance());
        for (Budget budget : finance.getBudgets()) {
            System.out.println(budget.getMonth() + " " + budget.getYear() + ": spent "
                    + budget.getTotalSpent() + " of " + budget.getMonthlyLimit()
                    + (budget.isOverBudget() ? " (over budget)" : ""));
        }
        for (SavingsGoal goal : finance.getSavingsGoals()) System.out.println(goal);
    }

    private static double number(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(scanner.nextLine().trim());
    }

    private static int integer(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine().trim());
    }

    private static LocalDate date(Scanner scanner) {
        System.out.print("Date (yyyy-mm-dd): ");
        return LocalDate.parse(scanner.nextLine().trim());
    }

    private static void save(FinanceStorage storage, FinanceManager finance) {
        try {
            storage.save(finance);
            System.out.println("Finance data saved.");
        } catch (IOException e) {
            System.out.println("Could not save finance data: " + e.getMessage());
        }
    }
}
