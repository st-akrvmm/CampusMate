package academic;

import utilities.InvalidDataException;

public class Exam extends AcademicActivity {
    private String room;
    private int durationMinutes;

    public Exam(String title, String courseName, String dueDate, double weight,
                String room, int durationMinutes) throws InvalidDataException {
        super(title, courseName, dueDate, weight);   // parent checks the shared fields
        if (room == null || room.trim().isEmpty()) {
            throw new InvalidDataException("Room cannot be empty");
        }
        if (durationMinutes <= 0) {
            throw new InvalidDataException("Duration must be more than 0");
        }
        this.room = room.trim();
        this.durationMinutes = durationMinutes;
    }

    public String getRoom() {
        return room;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    @Override
    public String getDescription() {
        return "Exam: " + getTitle() + " (" + getCourseName() + ") on " + getDueDate()
                + ", room " + room + ", " + durationMinutes + " min";
    }
}