package academic;

public class Student extends Person{
    int noOfCourses = 3;


    public Student(String name, int id, int noOfCourses) {
        super(name, id);
        this.noOfCourses = noOfCourses;
    }

    public void study(){
        System.out.println(name + " is studying!");
    }

    public void addCourse(int number_of_courses_added){
        noOfCourses = noOfCourses + number_of_courses_added;
        System.out.println("Successfully added " + number_of_courses_added + " Course(s)!");
    }

    public void dropCourse(int number_of_courses_dropped){
        noOfCourses = noOfCourses - number_of_courses_dropped;
        System.out.println("Successfully dropped " + number_of_courses_dropped + " Course(s)!");

    }

    @Override
    public void displaySummary(){
        System.out.println("Student name: " + name + "\n" +  " ID: " + id + "\n" + " No of courses: " + noOfCourses);

    }
}