package academic;

public class Student extends Person{
    int noOfCourses;


    public Student(String name, int id, int noOfCourses) {
        super(name, id);
        this.noOfCourses = noOfCourses;
    }

    void study(){
        return;
    }

    void addCourse(){
        return;
    }

    void dropCourse(){
        return;
    }

    @Override
    public void displaySummary(){
        System.out.println("Student name: " + name + "\n" +  " ID: " + id + "\n" + " No of courses: " + noOfCourses);

    }
}