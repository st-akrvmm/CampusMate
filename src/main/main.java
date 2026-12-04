package main;
import academic.Lecturer;
import academic.Student;

public class main {
    static void main(String[] args) {
        Student student = new Student("Akram", 97782, 3, "exmaplestudent@gmail.com");
        student.addCourse(7);
        student.dropCourse(7);
        student.addCourse(1);
        student.study();
        student.displaySummary();

        Lecturer l1 = new Lecturer("Joseph", 3949, "jo124@uni.edu", 5, "$59999");
        l1.displaySummary();
        l1.teach();
        l1.stopTeaching();

    }
}
