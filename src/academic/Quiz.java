package academic;

import utilities.InvalidDataException;

public class Quiz extends AcademicActivity {
    private int numberOfQuestions;
    private int timeLimitMinutes;
    private boolean openBook;

    // Creates a quiz and checks its question count and time limit.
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

    // Gets the number of questions in the quiz.
    public int getNumberOfQuestions() {
        return numberOfQuestions;
    }

    // Gets the quiz time limit in minutes.
    public int getTimeLimitMinutes() {
        return timeLimitMinutes;
    }

    // Checks whether the quiz is open book.
    public boolean isOpenBook() {
        return openBook;
    }

    // Calculates the average time available for each question.
    public String getTimePerQuestion() {
        return (double) timeLimitMinutes / numberOfQuestions + " minutes";
    }

    // Calculates how much each question is worth.
    public double getPointsPerQuestion() {
        return getWeight() / numberOfQuestions;
    }

    // Builds a description of the quiz details.
    public String getQuizDescription() {
        return "Quiz: " + getTitle() + " (" + getCourseName() + "), due " + getDueDate()
                + ", " + numberOfQuestions + " questions, " + timeLimitMinutes + " min"
                + (openBook ? ", open book" : ", closed book");
    }

    // Returns the quiz description.
    @Override
    public String getDescription() {
        return getQuizDescription();
    }
}
