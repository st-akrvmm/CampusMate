package academic;

import java.util.ArrayList;
import java.util.List;

public class Lecturer extends Person{
    private List<Course> courseTeach = new ArrayList<>();
    String salary;


    public Lecturer(String name, int id, String email, String salary) {
        super(name, id, email);
        this.salary = salary;
    }

    public void addCourse(Course t){
        courseTeach.add(t);
    }

    public void dropCourse(Course t){
        courseTeach.remove(t);
    }

    public int getCourseCount(){
        return courseTeach.size();
    }

    public void teach(){
        System.out.println(getName() + " is teaching!");
    }

    public void stopTeaching(){
        System.out.println(getName() + " has stopped teaching!");
    }

    public String getSalary(){
        return salary;
    }

    @Override
    public void displaySummary() {
        System.out.println("--- Lecturer ---");
        System.out.println("Name:  " + getName());
        System.out.println("ID:    " + getId());
        System.out.println("Email: " + getEmail());
        System.out.println("Salary: " + getSalary());
    }
}
