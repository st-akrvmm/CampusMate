package academic;

import java.util.ArrayList;
import java.util.List;

import utilities.InvalidDataException;

public class Lecturer extends Person{
    private List<Course> courseTeach = new ArrayList<>();
    private double salary;


    public Lecturer(String name, int newid, String email, double salary) throws InvalidDataException {
        super(name, newid, email);
        setSalary(salary);
    }

    public void addCourse(Course t) throws InvalidDataException {
        if (t == null) {
            throw new InvalidDataException("Error! Course cannot be null.");
        }

        for (Course course : courseTeach) {
            if (course.getCode().equalsIgnoreCase(t.getCode())) {
                throw new InvalidDataException("Error! Course already added.");
            }
        }

        courseTeach.add(t);
    }

    public void dropCourse(Course t){
        courseTeach.remove(t);
    }

    public int getCourseCount(){
        return courseTeach.size();
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courseTeach);
    }

    public void teach(){
        System.out.println(getName() + " is teaching!");
    }

    public void stopTeaching(){
        System.out.println(getName() + " has stopped teaching!");
    }

    public double getSalary(){
        return salary;
    }
//
    public void setSalary(double newSalary) throws InvalidDataException  {
            if(newSalary < 0 || newSalary == 0){
                throw new InvalidDataException("Error! Input a value greater than 0");
            }
            salary = newSalary;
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
