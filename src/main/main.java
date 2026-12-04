package main;

import academic.Course;
import academic.InvalidDataException;
import academic.Lecturer;
import academic.Student;

public class main {
    public static void main(String[] args) throws InvalidDataException {

        Student student = new Student("Akram", 97782, "examplestudent@gmail.com");
        Lecturer lecturer = new Lecturer("Jo", 97782, "examplestudent@gmail.com", 98789.78);

        Course chemistry = new Course("CHEM101", "Chemistry");   //instantiating lecturer course composition and making sure it runs
        lecturer.addCourse(chemistry);        lecturer.addCourse(chemistry);
        lecturer.addCourse(chemistry);
        lecturer.dropCourse(chemistry);
        lecturer.getCourseCount();
        lecturer.setSalary(50.00);
        System.out.println("Updated Salary = " + lecturer.getSalary());
        System.out.println("Courses; " + lecturer.getCourseCount());

//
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