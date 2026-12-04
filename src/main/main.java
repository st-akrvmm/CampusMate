package main;

import academic.Course;
import academic.InvalidDataException;
import academic.Lecturer;
import academic.Student;

import java.util.InputMismatchException;
import java.util.Scanner;

public class main {
    public static void main(String[] args) throws InvalidDataException {

        Student student = new Student("Akram", 97782, "examplestudent@gmail.com");
        Lecturer lecturer = new Lecturer("Jo", 97782, "examplestudent@gmail.com", 98789.78);

//        Course chemistry = new Course("CHEM101", "Chemistry");   //instantiating lecturer course composition and making sure it runs
////        lecturer.addCourse(chemistry);        lecturer.addCourse(chemistry);
////        lecturer.addCourse(chemistry);
////        lecturer.dropCourse(chemistry);
////        lecturer.getCourseCount();
////        System.out.println("Courses; " + lecturer.getCourseCount());

        Scanner scan = new Scanner(System.in);

        try {
            System.out.print("Enter value you want to update salary with: ");
            double salarySetting = scan.nextDouble();
            lecturer.setSalary(salarySetting);
        } catch (InvalidDataException e) {
            System.out.println(e.getMessage());
        } catch (InputMismatchException e){
            System.out.println("Error! Input a number please!");
        }
        finally {
            scan.close();
        }

        System.out.println("Salary = " + lecturer.getSalary());


//        Course math = new Course("MTH101", "Math");
//        Course physics = new Course("PHY101", "Physics");
//        Course biology = new Course("BIO103", "Biology");
//
//
//        student.addCourse(math);
//        student.addCourse(physics);
//        student.addCourse(biology);
//
//        student.dropCourse(physics);
//        System.out.println("Number of courses: " + student.getCourseCount());
//
//        student.displaySummary();
//
//        lecturer.teach();
    }
}