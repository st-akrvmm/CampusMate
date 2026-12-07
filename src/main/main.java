package main;

import academic.*;

import java.util.InputMismatchException;
import java.util.Scanner;

public class main {
    public static void main(String[] args) throws InvalidDataException {

        Student student = new Student("Akram", 97782, "examplestudent@gmail.com");
        Lecturer lecturer = new Lecturer("Jo", 97782, "examplestudent@gmail.com", 98789.78);
        Assignment a = new Assignment("Problem Set 1", "Math", "2026-12-12", 10);
        Assignment b = new Assignment("Problem Set 2", "Math", "2026-12-19", 10);
    }
}