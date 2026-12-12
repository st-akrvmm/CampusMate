package academic;

import utilities.InvalidDataException;

public class Enrollment {
    private Student student;
    private Course course;
    private String semester;
    private double score;       // 0 to 100
    private boolean completed;
    private GradingStrategy gradingStrategy;

    // Enrolls a student in a course using the selected grading rules.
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

    // Gets the student in this enrollment.
    public Student getStudent() {
        return student;
    }

    // Gets the enrolled course.
    public Course getCourse() {
        return course;
    }

    // Gets the grading rules used for this enrollment.
    public GradingStrategy getGradingStrategy() {
        return gradingStrategy;
    }

    // Changes the grading rules for this enrollment.
    public void setGradingStrategy(GradingStrategy gradingStrategy) throws InvalidDataException {
        if (gradingStrategy == null) {
            throw new InvalidDataException("Error! Grading Strategy cannot be empty!");
        }
        this.gradingStrategy = gradingStrategy;
    }

    // Gets the letter grade for the current score.
    public String getLetterGrade() {
        return gradingStrategy.getLetterGrade(score);
    }

    // Gets the grade points for the current score.
    public double getGradePoints() {
        return gradingStrategy.getGradePoints(score);
    }

    // Gets the semester for this enrollment.
    public String getSemester() {
        return semester;
    }

    // Gets the student's score.
    public double getScore() {
        return score;
    }

    // Sets a score from 0 to 100.
    public void setScore(double score) throws InvalidDataException {
        if (score < 0 || score > 100) {
            throw new InvalidDataException("Error! Score must be between 0 and 100");
        }
        this.score = score;
    }

    // Checks whether the course is complete.
    public boolean isCompleted() {
        return completed;
    }

    // Marks the course as complete.
    public void markCompleted() {
        completed = true;
    }

    // Describes the enrollment's progress and result.
    public String getStatus() {
        if (completed && gradingStrategy.isPassing(getScore())) {
            return "Completed - Passed";
        }
        if (completed && !gradingStrategy.isPassing(getScore())) {
            return "Completed - Failed";
        }
        return "In progress";
    }

    // Shows the student, course, semester, and status.
    @Override
    public String toString() {
        return student.getName() + " enrolled in " + course + " (" + semester + ") - " + getStatus();
    }
}
