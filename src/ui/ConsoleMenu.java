package ui;

import academic.*;
import finance.*;
import service.AcademicService;
import storage.CampusStorage;
import storage.FinanceStorage;
import utilities.InvalidDataException;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class ConsoleMenu {
    private Campus campus;
    private AcademicService service;
    private CampusStorage storage;
    private FinanceStorage financeStorage;
    private FinanceManager finance;
    private Scanner scanner;

    public ConsoleMenu(Campus campus, AcademicService service, CampusStorage storage,
                       FinanceManager finance, FinanceStorage financeStorage) {
        this.campus = campus;
        this.service = service;
        this.storage = storage;
        this.finance = finance;
        this.financeStorage = financeStorage;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            try {
                printMenu();
                String choice = ask("Choose an option: ");

                switch (choice) {
                    case "1":
                        addStudent();
                        break;
                    case "2":
                        addLecturer();
                        break;
                    case "3":
                        listPeople();
                        break;
                    case "4":
                        enrollStudent();
                        break;
                    case "5":
                        setScore();
                        break;
                    case "6":
                        showEnrollmentsAndGPA();
                        break;
                    case "7":
                        showAtRiskStudents();
                        break;
                    case "8":
                        financeMenu();
                        break;
                    case "0":
                        saveData();
                        System.out.println("Goodbye.");
                        return;
                    default:
                        System.out.println("Error! Choose a number from the menu.");
                }
            } catch (InvalidDataException e) {
                System.out.println(e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error! Invalid number entered.");
            } catch (NoSuchElementException e) {
                saveData();
                System.out.println("Goodbye.");
                return;
            }
        }
    }

    private void saveData() {
        try {
            storage.save(campus);
            financeStorage.save(finance);
            System.out.println("Data saved.");
        } catch (IOException e) {
            System.out.println("Error! Could not save data: " + e.getMessage());
        }
    }

    private void printMenu() {
        System.out.println("--- CampusMate menu ---");
        System.out.println("1) Add student");
        System.out.println("2) Add lecturer");
        System.out.println("3) List people");
        System.out.println("4) Enroll student in a course");
        System.out.println("5) Set score / complete enrollment");
        System.out.println("6) Show enrollments and GPA");
        System.out.println("7) Show at-risk students");
        System.out.println("8) Finance menu");
        System.out.println("0) Exit");
    }

    private String ask(String label) {
        System.out.print(label);
        return scanner.nextLine().trim();
    }

    private int askInt(String label) {
        return Integer.parseInt(ask(label));
    }

    private double askDouble(String label) {
        return Double.parseDouble(ask(label));
    }

    private void addStudent() throws InvalidDataException {
        Student student = new Student(
                ask("Enter name: "),
                askInt("Enter ID: "),
                ask("Enter email: "),
                null,
                ask("Enter major: "));
        campus.addPerson(student);
        System.out.println("Added student: " + student.getName());
    }

    private void addLecturer() throws InvalidDataException {
        Lecturer lecturer = new Lecturer(
                ask("Enter name: "),
                askInt("Enter ID: "),
                ask("Enter email: "),
                askDouble("Enter salary: "));
        campus.addPerson(lecturer);
        System.out.println("Added lecturer: " + lecturer.getName());
    }

    private void listPeople() {
        if (campus.getPersonCount() == 0) {
            System.out.println("No people registered yet.");
            return;
        }

        for (Person person : campus.getAllPeople()) {
            String type = person instanceof Student ? "Student" : "Lecturer";
            System.out.println(person.getName() + " (" + type + ", ID " + person.getId()
                    + ", " + person.getEmail() + ")");
        }
    }

    private Student findStudent() throws InvalidDataException {
        int id = askInt("Enter student ID: ");
        Person person = campus.findById(id);

        if (!(person instanceof Student)) {
            throw new InvalidDataException("Error! Student not found.");
        }

        return (Student) person;
    }

    private void enrollStudent() throws InvalidDataException {
        Student student = findStudent();

        Course course = new Course(
                ask("Enter course code: "),
                ask("Enter course title: "));
        String semester = ask("Enter semester: ");
        String type = ask("Grading type (Standard/PassFail): ");

        GradingStrategy strategy;
        if (type.equalsIgnoreCase("Standard")) {
            strategy = new StandardGradingStrategy();
        } else if (type.equalsIgnoreCase("PassFail")) {
            strategy = new PassFailGradingStrategy(askInt("Enter passing threshold: "));
        } else {
            throw new InvalidDataException("Error! Enter Standard or PassFail.");
        }

        Enrollment enrollment = service.enrollStudent(student, course, semester, strategy);
        System.out.println("Enrolled: " + enrollment);
    }

    private void setScore() throws InvalidDataException {
        Student student = findStudent();
        List<Enrollment> enrollments = student.getEnrollments();

        if (enrollments.isEmpty()) {
            throw new InvalidDataException("Error! Student has no enrollments.");
        }

        for (int i = 0; i < enrollments.size(); i++) {
            System.out.println((i + 1) + ") " + enrollments.get(i));
        }

        int index = askInt("Choose enrollment number: ");
        if (index < 1 || index > enrollments.size()) {
            throw new InvalidDataException("Error! Invalid enrollment number.");
        }

        Enrollment enrollment = enrollments.get(index - 1);
        enrollment.setScore(askDouble("Enter score 0 to 100: "));

        String done = ask("Completed? (yes/no): ");
        if (done.equalsIgnoreCase("yes") || done.equalsIgnoreCase("y")) {
            enrollment.markCompleted();
        }

        System.out.println("Updated: " + enrollment);
    }

    private void showEnrollmentsAndGPA() throws InvalidDataException {
        Student student = findStudent();

        if (student.getEnrollments().isEmpty()) {
            System.out.println("No enrollments yet.");
        } else {
            for (Enrollment enrollment : student.getEnrollments()) {
                System.out.println("  " + enrollment);
            }
        }

        System.out.println("GPA: " + String.format("%.2f", service.calculateGPA(student)));
    }

    private void showAtRiskStudents() throws InvalidDataException {
        List<Student> students = service.getAtRiskStudents(campus);

        if (students.isEmpty()) {
            System.out.println("No at-risk students.");
            return;
        }

        for (Student student : students) {
            System.out.println(student.getName() + " (ID " + student.getId() + ")");
        }
    }

    private void financeMenu() {
        while (true) {
            try {
                System.out.println("--- Finance menu ---");
                System.out.println("1) Add income");
                System.out.println("2) Add expense");
                System.out.println("3) Add budget");
                System.out.println("4) Add savings goal");
                System.out.println("5) Add savings to a goal");
                System.out.println("6) Show finance summary");
                System.out.println("0) Back");

                String choice = ask("Choose an option: ");

                switch (choice) {
                    case "1":
                        addIncome();
                        break;
                    case "2":
                        addExpense();
                        break;
                    case "3":
                        addBudget();
                        break;
                    case "4":
                        addSavingsGoal();
                        break;
                    case "5":
                        addSavingsToGoal();
                        break;
                    case "6":
                        showFinanceSummary();
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Error! Choose a number from the menu.");
                }
            } catch (FinanceException e) {
                System.out.println("Error! " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error! Invalid number entered.");
            } catch (DateTimeParseException e) {
                System.out.println("Error! Invalid date. Use yyyy-mm-dd.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void addIncome() {
        Income income = new Income(
                askDouble("Enter amount: "),
                ask("Enter source: "),
                LocalDate.parse(ask("Enter date (yyyy-mm-dd): ")),
                ask("Enter description: "));
        finance.addIncome(income);
        System.out.println("Added income: " + income.getSource() + " " + money(income.getAmount()));
    }

    private void addExpense() throws FinanceException {
        ExpenseCategory category;
        try {
            category = ExpenseCategory.valueOf(ask("Enter category (FOOD, TRANSPORT, SHOPPING, ENTERTAINMENT, EDUCATION, OTHER): ").toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Error! Unknown category.");
        }

        Expense expense = new Expense(
                ask("Enter description: "),
                askDouble("Enter amount: "),
                category,
                ask("Enter date: "));

        List<Budget> budgets = finance.getBudgets();
        if (!budgets.isEmpty()) {
            for (int i = 0; i < budgets.size(); i++) {
                Budget b = budgets.get(i);
                System.out.println((i + 1) + ") " + b.getMonth() + " " + b.getYear() + " limit " + money(b.getMonthlyLimit()));
            }
            int choice = askInt("Add to budget number (0 for none): ");
            if (choice < 0 || choice > budgets.size()) {
                throw new IllegalArgumentException("Error! Invalid budget number.");
            }
            if (choice > 0) {
                budgets.get(choice - 1).addExpense(expense);
            }
        }

        finance.addExpense(expense);
        System.out.println("Added expense: " + expense.getDescription() + " " + money(expense.getAmount()));
    }

    private void addBudget() {
        Budget budget = new Budget(
                askDouble("Enter monthly limit: "),
                ask("Enter month: "),
                askInt("Enter year: "));
        finance.addBudget(budget);
        System.out.println("Added budget: " + budget.getMonth() + " " + budget.getYear());
    }

    private void addSavingsGoal() {
        SavingsGoal goal = new SavingsGoal(
                ask("Enter goal name: "),
                askDouble("Enter target amount: "));
        finance.addSavingsGoal(goal);
        System.out.println("Added goal: " + goal.getGoalName());
    }

    private void addSavingsToGoal() {
        List<SavingsGoal> goals = finance.getSavingsGoals();
        if (goals.isEmpty()) {
            throw new IllegalArgumentException("Error! No savings goals yet.");
        }

        for (int i = 0; i < goals.size(); i++) {
            System.out.println((i + 1) + ") " + goals.get(i));
        }

        int choice = askInt("Choose goal number: ");
        if (choice < 1 || choice > goals.size()) {
            throw new IllegalArgumentException("Error! Invalid goal number.");
        }

        SavingsGoal goal = goals.get(choice - 1);
        goal.addSavings(askDouble("Enter amount: "));
        System.out.println("Updated: " + goal);
    }

    private void showFinanceSummary() {
        if (finance.getIncomes().isEmpty() && finance.getExpenses().isEmpty()
                && finance.getBudgets().isEmpty() && finance.getSavingsGoals().isEmpty()) {
            System.out.println("No finance records yet.");
            return;
        }

        for (Income income : finance.getIncomes()) {
            System.out.println("Income: " + income.getSource() + " " + money(income.getAmount())
                    + " on " + income.getDate() + " - " + income.getDescription());
        }

        for (Expense expense : finance.getExpenses()) {
            System.out.println("Expense: " + expense.getDescription() + " " + money(expense.getAmount())
                    + " (" + expense.getCategory() + ", " + expense.getDate() + ")");
        }

        for (Budget budget : finance.getBudgets()) {
            System.out.println("Budget " + budget.getMonth() + " " + budget.getYear()
                    + ": limit " + money(budget.getMonthlyLimit())
                    + ", spent " + money(budget.getTotalSpent())
                    + ", remaining " + money(budget.getRemainingBudget())
                    + (budget.isOverBudget() ? " OVER BUDGET" : ""));
        }

        for (SavingsGoal goal : finance.getSavingsGoals()) {
            System.out.println(goal);
        }

        System.out.println("Total income: " + money(finance.getTotalIncome()));
        System.out.println("Total expenses: " + money(finance.getTotalExpenses()));
        System.out.println("Balance: " + money(finance.getBalance()));
    }

    private String money(double amount) {
        return String.format("%.2f", amount);
    }
}
