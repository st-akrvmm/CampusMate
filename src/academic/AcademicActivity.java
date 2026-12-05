package academic;

public abstract class AcademicActivity {
    private String courseName;
    private String type; //Type of the assessment (Quiz, finals, midterms)
    private String dateDue;  //Due date of the assessment
    private int assessmentDuration;  //Duration to complete assessment type
    private int finalGrade;  //final grade of assessment in %

    public AcademicActivity(String courseName, String type, String dateDue, int duration, int grade){
        this.courseName = courseName;
        this.type = type;
        this.dateDue = dateDue;
        this.assessmentDuration = duration;
        this.finalGrade = grade;
    }

    public String getCourseName(){
        return courseName;
    }

    public int getFinalGrade(){
        return finalGrade;
    }

    public String getType(){
        return type;
    }

    public String getDateDue(){
        return dateDue;
    }

    public int getAssessmentDuration(){
        return assessmentDuration;
    }

}
