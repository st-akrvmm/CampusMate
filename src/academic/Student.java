package academic;
import java.util.ArrayList;
import java.util.List;

public class Student extends Person{
    private List<Course> courses = new ArrayList<>();

    public Student(String name, int id, String email) {
        super(name, id, email);
    }

    public void study(){
        System.out.println(name + " is studying!");
    }

    public void addCourse(Course c){
        courses.add(c);
    }

    public void dropCourse(Course c){
        courses.remove(c);
    }

    public int getCourseCount(){
        return courses.size();
    }

    @Override
    public String getName(){
        return name;
    }

    @Override
    public int getId(){
        return id;
    }

    @Override
    public String getEmail(){
        return email;
    }
    @Override
    public void displaySummary() {
        System.out.println("--- Student ---");
        System.out.println("Name:  " + getName());
        System.out.println("ID:    " + getId());
        System.out.println("Email: " + getEmail());
    }
}