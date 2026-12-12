package academic;

import utilities.InvalidDataException;

public class Enrollment {
    private Student student;
    private Course course;
    private String semester;
    private double score;       // 0 to 100
    private boolean completed;
    private GradingStrategy gradingStrategy;

    public Enrollment(Student student, Course course, String semester, GradingStrategy gradingStrategy) throws InvalidDataException {
        if (student == null || course == null) {
            throw new InvalidDataException("Error! Student and course cannot be null.");
        }
        if (semester == null || semester.trim().isEmpty()) {
            throw new InvalidDataException("Error! Semester cannot be empty.");
        }
        if(gradingStrategy == null){
            throw new InvalidDataException("Error! Grading Strategy cannot be empty!");
        }

        this.student = student;
        this.course = course;
        this.semester = semester.trim();
        this.gradingStrategy = gradingStrategy;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public GradingStrategy getGradingStrategy() {
        return gradingStrategy;
    }

    public void setGradingStrategy(GradingStrategy gradingStrategy) throws InvalidDataException {
        if (gradingStrategy == null) {
            throw new InvalidDataException("Error! Grading Strategy cannot be empty!");
        }
        this.gradingStrategy = gradingStrategy;
    }

    public String getLetterGrade() {
        return gradingStrategy.getLetterGrade(score);
    }

    public double getGradePoints() {
        return gradingStrategy.getGradePoints(score);
    }

    public String getSemester() {
        return semester;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) throws InvalidDataException {
        if (score < 0 || score > 100) {
            throw new InvalidDataException("Error! Score must be between 0 and 100");
        }
        this.score = score;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    public String getStatus() {
        if (completed && gradingStrategy.isPassing(getScore())) {
            return "Completed - Passed";
        }
        if (completed && !gradingStrategy.isPassing(getScore())) {
            return "Completed - Failed";
        }
        return "In progress";
    }

    @Override
    public String toString() {
        return student.getName() + " enrolled in " + course + " (" + semester + ") - " + getStatus();
    }
}
