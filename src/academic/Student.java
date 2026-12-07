package academic;
import java.util.ArrayList;
import java.util.List;

public class Student extends Person{
    private List<Course> courseStudy = new ArrayList<>();
    private Assignment assignment;

    public Student(String name, int id, String email, Assignment assignment) {
        super(name, id, email);
        this.assignment = assignment;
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

    public void getDescription(){
        assignment.getDescription();
    }

    @Override
    public void displaySummary() {
        System.out.println("--- Student ---");
        System.out.println("Name:  " + getName());
        System.out.println("ID:    " + getId());
        System.out.println("Email: " + getEmail());
    }
}