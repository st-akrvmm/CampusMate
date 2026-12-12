# CampusMate

CampusMate is a Java project for students and lecturers at a university. It models people, courses and academic activities like assignments, exams and quizzes.

Right now it is still a simple demo program. `main.java` creates a few sample students and a lecturer, adds courses to them, registers them in `Campus`, adds enrollments for Akram, and prints the courses and enrollments. There is no menu yet and no saved files yet.

## Team

We are a team of two.

- Akram Mohamed: academic side of the project, like students, lecturers, courses, activities and enrollments
- My teammate: the finance part of the project

## What is in the code so far

- `Person` is the parent class for `Student` and `Lecturer`. It checks the name, email and 9-digit ID.
- `Student` has a major, a list of courses, one academic activity, and enrollments.
- `Lecturer` has the courses he teaches and a salary value.
- `Course` just stores a course code and title.
- `AcademicActivity` is the parent of `Assignment`, `Exam` and `Quiz`. Each child writes its own description.
- `Campus` keeps a list of people and checks for duplicate IDs and emails using a list, a map and a set.
- `Enrollment` connects one student to one course for a semester. It also stores the score and whether the course is completed.
- `utilities.InvalidDataException` is used when data is invalid, for example an empty name, a bad email, or a score outside 0 to 100.

## How to run

You need a JDK. I used JDK 27.0.1.0.2. The code itself is basic Java and does not use any external libraries. There is no Maven setup yet.

From the project folder on Windows:

```powershell
javac -d out src\academic\*.java src\main\main.java
java -cp out main.main
```

On macOS or Linux:

```bash
javac -d out src/academic/*.java src/main/main.java
java -cp out main.main
```

You can also run `main.main` directly from IntelliJ.

The finance features have a separate console entry point. Compile and run it with:

```bash
javac -d out src/utilities/FileManager.java src/utilities/InvalidDataException.java src/finance/*.java src/storage/FinanceStorage.java
java -cp out finance.FinanceApp
```

Finance records are loaded from and saved to CSV files in `data/` when you exit.

The output should look like this:

```text
--- Akram courses ---
  CHEM101 - Chemistry
  CHEM102 - Advanced Chemistry
--- Joseph courses ---
CS101 - Java
--- Campus registry ---
People registered: 4
Found ID 202400610: Akram
--- Akram enrollments ---
  Akram enrolled in CHEM101 - Chemistry (Fall 2026) - Completed - Passed
  Akram enrolled in CS101 - Java (Fall 2026) - In progress
```

There is no login. The demo data is hard-coded in `src/main/main.java`.

## Sample data in the demo

- Student: Akram, ID 202400610, email amsani@uofcanada.edu.eg, major Data Analytics
- Student: Sani, ID 123456786, email examplestudent@gmail.com, major Mechanical Engineering
- Student: Tahir, ID 123456759, email tahir@example.com, no major
- Lecturer: Joseph, ID 123456789, email joseph@example.com
- Courses added in the demo: CHEM101, CHEM102 and CS101
- Activities created in the demo: Math assignments and a CS101 quiz
- Enrollments in the demo: Akram in CHEM101 (score 85, completed) and CS101 (in progress) for Fall 2026

## Notes

This is still a work in progress. Data is not saved between runs yet, and `main.java` is a demo instead of a proper menu.
