package main;

import academic.*;
import finance.*;
import service.AcademicService;
import storage.CampusStorage;
import storage.FinanceStorage;
import ui.ConsoleMenu;
import utilities.InvalidDataException;

import java.io.IOException;
import java.time.LocalDate;

public class main {
    public static void main(String[] args) throws InvalidDataException, FinanceException {
        CampusStorage storage = new CampusStorage();
        FinanceStorage financeStorage = new FinanceStorage();
        Campus campus;

        if (storage.fileExists()) {
            try {
                campus = storage.load();
                System.out.println("Loaded saved data.");
            } catch (InvalidDataException | IOException | NumberFormatException e) {
                System.out.println("Error! Could not load saved data. Starting with sample data.");
                campus = seedCampus();
            }
        } else {
            campus = seedCampus();
        }

        FinanceManager finance;
        try {
            finance = financeStorage.hasSavedData() ? financeStorage.load() : seedFinance();
        } catch (IOException e) {
            System.out.println("Error! Could not load finance data: " + e.getMessage());
            return;
        }

        ConsoleMenu menu = new ConsoleMenu(campus, new AcademicService(), storage,
                finance, financeStorage);
        menu.start();
    }

    private static FinanceManager seedFinance() throws FinanceException {
        FinanceManager finance = new FinanceManager();
        Expense books = new Expense("Books", 200, ExpenseCategory.EDUCATION, "2026-12-02");
        Budget budget = new Budget(1000, "December", 2026);
        budget.addExpense(books);
        finance.addBudget(budget);
        finance.addExpense(books);
        finance.addIncome(new Income(5000, "Salary", LocalDate.of(2026, 12, 1), "Monthly salary"));
        SavingsGoal laptop = new SavingsGoal("Laptop", 10000);
        laptop.addSavings(500);
        finance.addSavingsGoal(laptop);
        return finance;
    }

    private static Campus seedCampus() throws InvalidDataException {

        AcademicActivity a1 = new Assignment("Problem Set 1", "Math", "2026-12-12", 10);
        AcademicActivity a2 = new Assignment("Problem Set 1", "Math", "2026-12-12", 10);
        AcademicActivity a3 = new Assignment("Problem Set 2", "Math", "2026-12-19", 10);

        Student student1 = new Student("Akram", 202400610, "amsani@uofcanada.edu.eg", a1, "Data Analytics");
        Student student2 = new Student("Sani", 123456786, "examplestudent@gmail.com", a2, "Mechanical Engineering");
        Student student3 = new Student("Tahir", 123456759, "tahir@example.com", a3, "");

        Course chem101 = new Course("CHEM101", "Chemistry");
        Course chem102 = new Course("CHEM102", "Advanced Chemistry");
        student1.addCourse(chem101);
        student1.addCourse(chem102);

        Lecturer lecturer1 = new Lecturer("Joseph", 123456789, "joseph@example.com", 98789.78);
        Course cs101 = new Course("CS101", "Java");
        lecturer1.addCourse(cs101);

        // sample people registered in Campus
        Campus campus = new Campus();
        campus.addPerson(student1);
        campus.addPerson(student2);
        campus.addPerson(student3);
        campus.addPerson(lecturer1);

        // sample enrollments for Akram
        Enrollment enrollment1 = new Enrollment(student1, chem101, "Fall 2026", new PassFailGradingStrategy(50));
        enrollment1.setScore(85);
        enrollment1.markCompleted();
        Enrollment enrollment2 = new Enrollment(student1, cs101, "Fall 2026", new StandardGradingStrategy());
        student1.addEnrollment(enrollment1);
        student1.addEnrollment(enrollment2);

        return campus;
    }
}
