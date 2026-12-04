package academic;
import java.util.ArrayList;
import java.util.List;

public class Student extends Person{
    private final List<Course> coursesStudy = new ArrayList<>();

    public Student(String name, int id, String email) {
        super(name, id, email);
    }

    public void study(){
        System.out.println(name + " is studying!");
    }

    public void addCourse(Course c){
        coursesStudy.add(c);
    }

    public void dropCourse(Course c){
        coursesStudy.remove(c);
    }

    public int getCourseCount(){
        return coursesStudy.size();
    }

    @Override
    public void displaySummary() {
        System.out.println("--- Student ---");
        System.out.println("Name:  " + getName());
        System.out.println("ID:    " + getId());
        System.out.println("Email: " + getEmail());
    }
}