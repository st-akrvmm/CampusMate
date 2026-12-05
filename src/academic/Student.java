package academic;
import java.util.ArrayList;
import java.util.List;

public class Student extends Person{
    private List<Course> courseStudy = new ArrayList<>();
    private Assignment assignment;

    public Student(String name, int id, String email) {
        super(name, id, email);
        this.assignment = new Assignment("Math", "Problem Set", "2026-12-12", 60, 0, false, assignment.student);
    }

    public void study(){
        System.out.println(getName() + " is studying!");
    }

    public void addCourse(Course c){
        courseStudy.add(c);
    }

    public void dropCourse(Course c){
        courseStudy.remove(c);
    }

    public int getCourseCount(){
        return courseStudy.size();
    }

    @Override
    public void displaySummary() {
        System.out.println("--- Student ---");
        System.out.println("Name:  " + getName());
        System.out.println("ID:    " + getId());
        System.out.println("Email: " + getEmail());
    }
}