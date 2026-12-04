package academic;

public class Lecturer extends Person{
    int noOfCourses_teach;
    String salary;


    public Lecturer(String name, int id, String email, int noOfCourses_teach, String salary) {
        super(name, id, email);
        this.noOfCourses_teach = noOfCourses_teach;
        this.salary = salary;
    }

    public void teach(){
        System.out.println(name + " is teaching!");
    }

    public void stopTeaching(){
        System.out.println(name + " has stopped teaching!");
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

    public int getNoOfCourses_teach(){
        return noOfCourses_teach;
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
