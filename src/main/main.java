package main;

import academic.*;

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
        Student student3 = new Student("Tahir", 123456759, "examplestudent@gmail.com", a3, "");

        Quiz q1 = new Quiz("Variables Quiz", "CS101", "2026-12-12", 10, 20, 30, false);

        student1.addCourse(new Course("CHEM101", "Chemistry"));
        student1.addCourse(new Course("CHEM102", "Advanced Chemistry"));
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
        lecturer1.addCourse(new Course("CS101", "Java"));
        System.out.println("--- " + lecturer1.getName() + " courses ---");
        for (Course c : lecturer1.getCourses()) {
            System.out.println(c);
        }

    }
}