package academic;

import utilities.InvalidDataException;

public abstract class AcademicActivity {
    private String title;
    private String courseName;
    private String dueDate;
    private double weight;      // percent of the course grade
    private double score;       // 0 to 100
    private boolean completed;

    public AcademicActivity(String title, String courseName, String dueDate, double weight)
            throws InvalidDataException {
        if (title == null || title.trim().isEmpty()
                || courseName == null || courseName.trim().isEmpty()
                || dueDate == null || dueDate.trim().isEmpty()) {
            throw new InvalidDataException("Title, course and due date cannot be empty");
        }
        if (weight < 0 || weight > 100) {
            throw new InvalidDataException("Weight must be between 0 and 100");
        }
        this.title = title.trim();
        this.courseName = courseName.trim();
        this.dueDate = dueDate.trim();
        this.weight = weight;
    }

    public String getTitle() {
        return title;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getDueDate() {
        return dueDate;
    }

    public double getWeight() {
        return weight;
    }

    public double getScore() {
        return score;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setScore(double score) throws InvalidDataException {
        if (score < 0 || score > 100) {
            throw new InvalidDataException("Score must be between 0 and 100");
        }
        this.score = score;
    }

    public void markCompleted() {
        completed = true;
    }

    // each child must write its own version
    public abstract String getDescription();
}