package storage;

import academic.*;
import utilities.FileManager;
import utilities.InvalidDataException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Converts Campus objects to text lines and back.
// File reading/writing itself is done by utilities.FileManager.
public class CampusStorage {
    private String fileName;
    private FileManager fileManager = new FileManager();

    public CampusStorage() {
        this.fileName = "campus.csv";
    }

    public CampusStorage(String fileName) {
        this.fileName = fileName;
    }

    public boolean fileExists() {
        return fileManager.fileExists(fileName);
    }

    public void save(Campus campus) throws IOException {
        List<String> lines = new ArrayList<>();

        for (Person person : campus.getAllPeople()) {
            if (person instanceof Student) {
                Student student = (Student) person;
                lines.add("STUDENT," + student.getId() + "," + clean(student.getName())
                        + "," + clean(student.getEmail()) + "," + clean(student.getMajor()));
            } else if (person instanceof Lecturer) {
                Lecturer lecturer = (Lecturer) person;
                lines.add("LECTURER," + lecturer.getId() + "," + clean(lecturer.getName())
                        + "," + clean(lecturer.getEmail()) + "," + lecturer.getSalary());
            }
        }

        for (Person person : campus.getAllPeople()) {
            if (person instanceof Student) {
                Student student = (Student) person;
                for (Enrollment e : student.getEnrollments()) {
                    lines.add("ENROLLMENT," + student.getId() + "," + clean(e.getCourse().getCode())
                            + "," + clean(e.getCourse().getTitle()) + "," + clean(e.getSemester())
                            + "," + e.getScore() + "," + e.isCompleted()
                            + "," + strategyLine(e.getGradingStrategy()));
                }
            }
        }

        fileManager.saveRecords(fileName, lines);
    }

    public Campus load() throws IOException, InvalidDataException {
        Campus campus = new Campus();
        Map<Integer, Student> studentsById = new HashMap<>();

        for (String line : fileManager.loadRecords(fileName)) {
            if (line.trim().isEmpty()) {
                continue;
            }

            String[] p = line.split(",", -1);

            if (p[0].equals("STUDENT")) {
                Student student = new Student(p[2], Integer.parseInt(p[1]), p[3], null, p[4]);
                campus.addPerson(student);
                studentsById.put(student.getId(), student);
            } else if (p[0].equals("LECTURER")) {
                Lecturer lecturer = new Lecturer(p[2], Integer.parseInt(p[1]), p[3], Double.parseDouble(p[4]));
                campus.addPerson(lecturer);
            } else if (p[0].equals("ENROLLMENT")) {
                Student student = studentsById.get(Integer.parseInt(p[1]));
                if (student == null) {
                    throw new InvalidDataException("Error! Enrollment student not found in data file.");
                }

                Course course = new Course(p[2], p[3]);
                GradingStrategy strategy;
                if (p[7].equals("PASSFAIL")) {
                    strategy = new PassFailGradingStrategy(Integer.parseInt(p[8]));
                } else {
                    strategy = new StandardGradingStrategy();
                }

                Enrollment enrollment = new Enrollment(student, course, p[4], strategy);
                enrollment.setScore(Double.parseDouble(p[5]));
                if (Boolean.parseBoolean(p[6])) {
                    enrollment.markCompleted();
                }
                student.addEnrollment(enrollment);
            } else {
                throw new InvalidDataException("Error! Unknown line in data file: " + line);
            }
        }

        return campus;
    }

    private String strategyLine(GradingStrategy strategy) {
        if (strategy instanceof PassFailGradingStrategy) {
            PassFailGradingStrategy passFail = (PassFailGradingStrategy) strategy;
            return "PASSFAIL," + passFail.getPassingThreshold();
        }
        return "STANDARD,0";
    }

    // commas are the field separator, so strip them from text fields
    private String clean(String text) {
        return text.replace(",", " ");
    }
}
