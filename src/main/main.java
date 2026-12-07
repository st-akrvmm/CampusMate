package main;

import academic.*;

import java.util.InputMismatchException;
import java.util.Scanner;

public class main {
    public static void main(String[] args) throws InvalidDataException {

        Assignment a1 = new Assignment("Problem Set 1", "Math", "2026-12-12", 10);
        Assignment a2 = new Assignment("Problem Set 1", "Math", "2026-12-12", 10);
        Assignment a3 = new Assignment("Problem Set 2", "Math", "2026-12-19", 10);

        Student student1 = new Student("Akram", 97782, "examplestudent@gmail.com", a1);
        Student student2 = new Student("Sani", 67893, "examplestudent@gmail.com", a2);
        Student student3 = new Student("Akram", 97782, "examplestudent@gmail.com", a3);

        Lecturer lecturer1 = new Lecturer("Joseph", 00000, "examplestudent@gmail.com", 98789.78);
        try{
            lecturer1.setId(132004567);
        } catch (InvalidDataException e){
            System.out.println(e.getMessage());
        }

        lecturer1.displaySummary();
    }
}