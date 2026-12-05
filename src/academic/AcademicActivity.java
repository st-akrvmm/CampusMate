package academic;

public abstract class AcademicActivity {
    private String courseName;
    private String type; //Type of the assessment (Quiz, finals, midterms)
    private String dateDue;  //Due date of the assessment
    private int assessmentDuration;  //Duration to complete assessment type
    private int finalGrade;  //final grade of assessment in %
    private boolean status;

    public AcademicActivity(String courseName, String type, String dateDue, int assessmentDuration, int grade, boolean status){
        this.courseName = courseName;
        this.type = type;
        this.dateDue = dateDue;
        this.assessmentDuration = assessmentDuration;
        this.finalGrade = grade;
        this.status = status;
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

    public boolean getStatus(){
        return status;
    }

    protected void setStatus(boolean status) {
        this.status = status;
    }


}
