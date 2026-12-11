package academic;

import utilities.InvalidDataException;

public class Quiz extends AcademicActivity {
    private int numberOfQuestions;
    private int timeLimitMinutes;
    private boolean openBook;

    public Quiz(String title, String courseName, String dueDate, double weight,
                int numberOfQuestions, int timeLimitMinutes, boolean openBook)
            throws InvalidDataException {
        super(title, courseName, dueDate, weight);   // parent checks the shared fields

        if (numberOfQuestions <= 0) {
            throw new InvalidDataException("Number of questions must be more than 0");
        }
        if (timeLimitMinutes <= 0) {
            throw new InvalidDataException("Time limit must be more than 0");
        }

        this.numberOfQuestions = numberOfQuestions;
        this.timeLimitMinutes = timeLimitMinutes;
        this.openBook = openBook;
    }

    public int getNumberOfQuestions() {
        return numberOfQuestions;
    }

    public int getTimeLimitMinutes() {
        return timeLimitMinutes;
    }

    public boolean isOpenBook() {
        return openBook;
    }

    public String getTimePerQuestion() {
        return (double) timeLimitMinutes / numberOfQuestions + " minutes";
    }

    public double getPointsPerQuestion() {
        return getWeight() / numberOfQuestions;
    }

    public String getQuizDescription() {
        return "Quiz: " + getTitle() + " (" + getCourseName() + "), due " + getDueDate()
                + ", " + numberOfQuestions + " questions, " + timeLimitMinutes + " min"
                + (openBook ? ", open book" : ", closed book");
    }

    @Override
    public String getDescription() {
        return getQuizDescription();
    }
}