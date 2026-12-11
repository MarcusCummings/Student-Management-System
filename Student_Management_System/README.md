# Student Management System (Java Console Application)

A console-based Java application for maintaining student records and academic marks. It is designed as a learning project demonstrating object-oriented programming concepts.

## Features

- Add a student with ID, name, email, course and marks.
- List all student records.
- Search by student ID.
- Update student details and marks.
- Delete a student record.
- Display an academic report with an automatically calculated grade.
- Validate required fields, email format, marks and menu input.
- Persist records in `data/students.csv`, so data remains after the application closes.

## Requirements

- Java Development Kit (JDK) 17 or later.
- No external libraries are required.

## Run from the project root

### Option 1: Compile and run with the JDK

**Windows (PowerShell):**
```powershell
javac -d out src/main/java/com/gisma/sms/model/*.java src/main/java/com/gisma/sms/repository/*.java src/main/java/com/gisma/sms/service/*.java src/main/java/com/gisma/sms/util/*.java src/main/java/com/gisma/sms/Main.java
java -cp out com.gisma.sms.Main
```

**macOS / Linux:**
```bash
mkdir -p out
javac -d out src/main/java/com/gisma/sms/model/*.java src/main/java/com/gisma/sms/repository/*.java src/main/java/com/gisma/sms/service/*.java src/main/java/com/gisma/sms/util/*.java src/main/java/com/gisma/sms/Main.java
java -cp out com.gisma.sms.Main
```

The program creates `data/students.csv` automatically on first run.

### Option 2: IntelliJ IDEA / Eclipse / VS Code

Open the folder as a Java project, set the JDK to version 17 or later, and run `Main.java`.

## Project structure

```text
Student_Management_System/
├── data/
│   └── students.csv
├── docs/
│   ├── Project_Report_Draft.md
│   └── Video_Demonstration_Script.md
├── src/main/java/com/gisma/sms/
│   ├── Main.java
│   ├── model/
│   │   ├── Person.java
│   │   └── Student.java
│   ├── repository/
│   │   ├── StudentRepository.java
│   │   └── CsvStudentRepository.java
│   ├── service/
│   │   ├── GradeCalculator.java
│   │   └── StudentService.java
│   └── util/
│       └── InputHelper.java
└── README.md
```

## OOP concepts demonstrated

- **Encapsulation:** Student and Person fields are private and accessed through methods.
- **Inheritance:** `Student` extends the abstract `Person` class.
- **Abstraction:** `Person` and the `StudentRepository` interface define contracts.
- **Polymorphism:** `CsvStudentRepository` implements `StudentRepository` and is used through the interface type in `Main`.
- **Separation of concerns:** The console interface, service logic, model and persistence code are separated.

## Grade scale used in this example

| Marks | Grade |
|---:|---|
| 90–100 | A+ |
| 80–89.99 | A |
| 70–79.99 | B |
| 60–69.99 | C |
| 50–59.99 | D |
| Below 50 | F |

This is an example scale for the project. Confirm whether your tutor expects a different grading scale before submission.

## Data storage

Student records are stored locally in a CSV file at `data/students.csv`. Back up this file before deleting or replacing it. Do not store real sensitive student data in a public repository.

## Before submission

1. Compile and run the application on the computer used for your demonstration.
2. Test each menu option, including invalid input and duplicate student IDs.
3. Capture genuine screenshots of your own running application for the report.
4. Replace all placeholders in the report draft with your own details and verified results.
5. Confirm the module's AI-use and disclosure requirements with your tutor, and disclose assistance as required.
6. Upload the source code and documentation to your repository.
7. Do not make repository changes after the assessment deadline, as stated in the assessment brief.
