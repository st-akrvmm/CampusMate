package ui;

import academic.*;
import service.AcademicService;
import storage.CampusStorage;
import utilities.InvalidDataException;

import java.io.IOException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class ConsoleMenu {
    private Campus campus;
    private AcademicService service;
    private CampusStorage storage;
    private Scanner scanner;

    public ConsoleMenu(Campus campus, AcademicService service, CampusStorage storage) {
        this.campus = campus;
        this.service = service;
        this.storage = storage;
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
            System.out.println("Data saved.");
        } catch (IOException e) {
            System.out.println("Error! Could not save data.");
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
}
