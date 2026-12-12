package service;

import academic.Enrollment;
import academic.Student;
import utilities.InvalidDataException;

public class AcademicService {
    public double calculateGPA(Student student) throws utilities.InvalidDataException {
        if(student == null) throw new InvalidDataException("Error! Student cannot be empty"){
        };

        double total = 0.0;
        int count = 0;

        for(Enrollment e : student.getEnrollments()){
            if(e.isCompleted()){
                total += e.getGradePoints();
                count ++;
            }
        }
        return count == 0 ? 0.0 : total/count;
    }
}
