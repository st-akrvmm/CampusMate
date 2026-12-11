package main;

import academic.*;
import utilities.InvalidDataException;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class main {
    public static void main(String[] args) throws InvalidDataException {

        AcademicActivity a1 = new Assignment("Problem Set 1", "Math", "2026-12-12", 10);
        AcademicActivity a2 = new Assignment("Problem Set 1", "Math", "2026-12-12", 10);
        AcademicActivity a3 = new Assignment("Problem Set 2", "Math", "2026-12-19", 10);

        Student student1 = new Student("Akram", 202400610, "amsani@uofcanada.edu.eg", a1, "Data Analytics");
        Student student2 = new Student("Sani", 123456786, "examplestudent@gmail.com", a2, "Mechanical Engineering");
        Student student3 = new Student("Tahir", 123456759, "tahir@example.com", a3, "");

        Quiz q1 = new Quiz("Variables Quiz", "CS101", "2026-12-12", 10, 20, 30, false);

        Course chem101 = new Course("CHEM101", "Chemistry");
        Course chem102 = new Course("CHEM102", "Advanced Chemistry");
        student1.addCourse(chem101);
        student1.addCourse(chem102);
//
//        student1.displaySummary();
//        student1.study();
//        student3.study();
//        student1.getDescription();

        // Test getCourses() on Student
        System.out.println("--- " + student1.getName() + " courses ---");
        for (Course c : student1.getCourses()) {
            System.out.println("  " + c);
        }



        // Test getCourses() on Lecturer
        Lecturer lecturer1 = new Lecturer("Joseph", 123456789, "joseph@example.com", 98789.78);
        Course cs101 = new Course("CS101", "Java");
        lecturer1.addCourse(cs101);
        System.out.println("--- " + lecturer1.getName() + " courses ---");
        for (Course c : lecturer1.getCourses()) {
            System.out.println(c);
        }

        // Test Campus and Enrollment
        Campus campus = new Campus();
        campus.addPerson(student1);
        campus.addPerson(student2);
        campus.addPerson(student3);
        campus.addPerson(lecturer1);

        System.out.println("--- Campus registry ---");
        System.out.println("People registered: " + campus.getPersonCount());
        System.out.println("Found ID 202400610: " + campus.findById(202400610).getName());

        Enrollment enrollment1 = new Enrollment(student1, chem101, "Fall 2026", new PassFailGradingStrategy(50));
        enrollment1.setScore(85);
        enrollment1.markCompleted();
        enrollment1.getLetterGrade();
        System.out.println(enrollment1.getLetterGrade());
        System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&");
        Enrollment enrollment2 = new Enrollment(student1, cs101, "Fall 2026", new StandardGradingStrategy());
        student1.addEnrollment(enrollment1);
        student1.addEnrollment(enrollment2);

        System.out.println("--- " + student1.getName() + " enrollments ---");
        for (Enrollment enrollment : student1.getEnrollments()) {
            System.out.println("  " + enrollment);
        }

        GradingStrategy s = new StandardGradingStrategy(); System.out.println(s.getLetterGrade(85));
        GradingStrategy t = new PassFailGradingStrategy(50); System.out.println(t.getLetterGrade(90));

    }
}