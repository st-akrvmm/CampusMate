package academic;

public class Student extends Person{
    int noOfCourses = 3;


    public Student(String name, int id, int noOfCourses, String email) {
        super(name, id, email);
        this.noOfCourses = noOfCourses;
    }

    public void study(){
        System.out.println(name + " is studying!");
    }

    public void addCourse(int number_of_courses_added){
        noOfCourses = noOfCourses + number_of_courses_added;
        System.out.println("Successfully added " + number_of_courses_added + " Course(s)!");
        System.out.println("Current number of course(s): " + noOfCourses);

    }

    public void dropCourse(int number_of_courses_dropped){
        noOfCourses = noOfCourses - number_of_courses_dropped;
        System.out.println("Successfully dropped " + number_of_courses_dropped + " Course(s)!");
        System.out.println("Current number of course(s): " + noOfCourses);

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