package academic;

import utilities.InvalidDataException;

public abstract class AcademicActivity {
    private String title;
    private String courseName;
    private String dueDate;
    private double weight;      // percent of the course grade
    private double score;       // 0 to 100
    private boolean completed;

    // Creates an activity and checks its shared details.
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

    // Gets the activity title.
    public String getTitle() {
        return title;
    }

    // Gets the course this activity belongs to.
    public String getCourseName() {
        return courseName;
    }

    // Gets the activity due date.
    public String getDueDate() {
        return dueDate;
    }

    // Gets the activity's percentage of the course grade.
    public double getWeight() {
        return weight;
    }

    // Gets the activity score.
    public double getScore() {
        return score;
    }

    // Checks whether this activity is complete.
    public boolean isCompleted() {
        return completed;
    }

    // Sets a score from 0 to 100.
    public void setScore(double score) throws InvalidDataException {
        if (score < 0 || score > 100) {
            throw new InvalidDataException("Score must be between 0 and 100");
        }
        this.score = score;
    }

    // Marks this activity as complete.
    public void markCompleted() {
        completed = true;
    }

    // Each activity type provides its own description.
    public abstract String getDescription();
}
