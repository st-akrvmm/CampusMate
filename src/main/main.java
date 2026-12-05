package main;

import academic.*;

import java.util.InputMismatchException;
import java.util.Scanner;

public class main {
    public static void main(String[] args) throws InvalidDataException {

        Student student = new Student("Akram", 97782, "examplestudent@gmail.com");
        Lecturer lecturer = new Lecturer("Jo", 97782, "examplestudent@gmail.com", 98789.78);
//
//        try {
//            System.out.print("Enter value you want to update salary with: ");
//            double salarySetting = scan.nextDouble();
//            lecturer.setSalary(salarySetting);
//        } catch (InvalidDataException e) {
//            System.out.println(e.getMessage());
//        } catch (InputMismatchException e){
//            System.out.println("Error! Input a number please!");
//        }
//        finally {
//            scan.close();
//        }
//
//        System.out.println("Salary = " + lecturer.getSalary());

        Assignment assignment = new Assignment("Math", "Problem Set", "2026-12-12", 60, 0, false, student);
        assignment.submitAssignment();

    }
}