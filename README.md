# CampusMate

CampusMate is a Java project for students and lecturers at a university. It models people, courses and academic activities like assignments, exams and quizzes.

Right now `main.java` loads saved data from `data/campus.csv` when the file exists, otherwise it starts with sample students, a lecturer and two enrollments for Akram. It then opens a console menu. From the menu you can add people, enroll students, set scores, and see enrollments, GPA and at-risk students. Option 8 opens a finance menu for income, expenses, budgets and savings goals. Data saves when you exit the menu.

## Team

We are a team of two.

- Akram: academic side of the project, like students, lecturers, courses, activities and enrollments
- Joury: the finance part of the project: Budget, Expense, Income and SavingGoal

## What is in the code so far

- `Person` is the parent class for `Student` and `Lecturer`. It checks the name, email and 9-digit ID.
- `Student` has a major, a list of courses, one academic activity, and enrollments.
- `Lecturer` has the courses he teaches and a salary value.
- `Course` just stores a course code and title.
- `AcademicActivity` is the parent of `Assignment`, `Exam` and `Quiz`. Each child writes its own description.
- `Campus` keeps a list of people and checks for duplicate IDs and emails using a list, a map and a set.
- `Enrollment` connects one student to one course for a semester. It also stores the score, whether the course is completed, and a grading strategy. `GradingStrategy` is an interface with two implementations, `StandardGradingStrategy` and `PassFailGradingStrategy`, so the same enrollment can use different grading rules.
- `AcademicService` in the `service` package calculates GPA from a student's completed enrollments, enrolls students with a 5-course-per-semester limit, and finds at-risk students (failed a completed course or GPA below 2.0).
- `ConsoleMenu` in the `ui` package is the console menu. It catches invalid input and domain errors and prints the error message instead of crashing. It saves data when you exit.
- `CampusStorage` in the `storage` package converts people and enrollments to lines in `data/campus.csv` and back. File reading and writing is done by `FileManager` in `utilities`, teammate finance code that already uses try-with-resources.
- `FinanceManager` and the finance classes (`Income`, `Expense`, `Budget`, `SavingsGoal`, `ExpenseCategory`) in the `finance` package manage the finance features. `FinanceStorage` saves and loads these records in CSV files under `data/`.
- `utilities.InvalidDataException` is used when data is invalid, for example an empty name, a bad email, or a score outside 0 to 100.

## How to run

You need a JDK. I used JDK 27.0.1.0.2. The code itself is basic Java and does not use any external libraries, JUnit is only used for tests. A `pom.xml` is included, manual javac commands below work too.

From the project folder on Windows:

```powershell
javac -d out src\utilities\*.java src\academic\*.java src\service\*.java src\storage\*.java src\ui\*.java src\finance\*.java src\main\main.java
java -cp out main.main
```

On macOS or Linux:

```bash
javac -d out src/utilities/*.java src/academic/*.java src/service/*.java src/storage/*.java src/ui/*.java src/finance/*.java src/main/main.java
java -cp out main.main
```

You can also run `main.main` directly from IntelliJ.

## Tests

Run `mvn test`. Tests live in `test/tests` and cover grading policies, GPA, duplicate ID/email/enrollment checks, the semester course limit, at-risk detection, save/load round-trip, finance totals, and finance CSV persistence. Manual javac commands above do not compile the tests.

Choosing option 6 for Akram should look like this:

```text
--- CampusMate menu ---
1) Add student
...
0) Exit
Choose an option: 6
Enter student ID: 202400610
  Akram enrolled in CHEM101 - Chemistry (Fall 2026) - Completed - Passed
  Akram enrolled in CS101 - Java (Fall 2026) - In progress
GPA: 4.00
--- CampusMate menu ---
...
Choose an option: 0
Data saved.
Goodbye.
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
- Saved data file: `data/campus.csv`, written when you exit the menu

## Notes

This is still a work in progress. Academic data saves to `data/campus.csv`; finance data saves to `data/incomes.csv`, `data/expenses.csv`, `data/budgets.csv`, and `data/savings-goals.csv` when you exit. Course lists are not saved, only people and enrollments.


