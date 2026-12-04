package academic;

public class Lecturer extends Person{
    int noOfCourses_teach;
    int salary;


    public Lecturer(String name, int id, String email, int noOfCourses, int salary) {
        super(name, id, email);
        this.noOfCourses_teach = noOfCourses;
        this.salary = salary;
    }

    public String getName(){
        return name;
    }


    public int getId(){
        return id;
    }


    public String getEmail(){
        return email;
    }

    public int getNoOfCourses_teach(){
        return noOfCourses_teach;
    }

    @Override
    public void displaySummary() {
        System.out.println("--- Lecturer ---");
        System.out.println("Name:  " + getName());
        System.out.println("ID:    " + getId());
        System.out.println("Email: " + getEmail());
    }
}
