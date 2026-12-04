package main;
import academic.Student;

public class main {
    static void main(String[] args) {
        Student student = new Student("Akram", 97782, 3, "exmaple.com");
        student.addCourse(7);
        student.dropCourse(7);
        student.addCourse(1);
        student.study();
        student.displaySummary();



    }
}
