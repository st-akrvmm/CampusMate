package main;

import academic.*;

import java.util.InputMismatchException;
import java.util.Scanner;

public class main {
    public static void main(String[] args) throws InvalidDataException {

        Student student = new Student("Akram", 97782, "examplestudent@gmail.com");
        Lecturer lecturer = new Lecturer("Jo", 97782, "examplestudent@gmail.com", 98789.78);
        Assignment assignment = new Assignment("Math", "Math", "11-43-36", 56.9);

    }
}