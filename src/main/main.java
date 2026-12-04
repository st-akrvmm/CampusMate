package main;

import academic.Course;
import academic.InvalidDataException;
import academic.Student;

public class main {
    public static void main(String[] args) throws InvalidDataException {

        Student student = new Student("Akram", 97782, "examplestudent@gmail.com");

        Course math = new Course("MTH101", "Math");
        Course physics = new Course("PHY101", "Physics");
        Course biology = new Course("BIO103", "Biology");


        student.addCourse(math);
        student.addCourse(physics);
        student.addCourse(biology);


        student.dropCourse(physics);
        student.getCourseCount();
        System.out.println("Number of courses: " + student.getCourseCount());

        student.displaySummary();
    }
}