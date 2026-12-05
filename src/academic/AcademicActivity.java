package academic;

public abstract class AcademicActivity {
    String courseName;
    String type; //Type of the assessment (Quiz, finals, midterms)
    String dateDue;  //Due date of the assessment
    int duration;  //Duration to complete assessment type
    int grade;  //final grade of assessment in %

    public AcademicActivity(String name, String type, String dateDue, int duration){

    }

}
