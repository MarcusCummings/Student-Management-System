# B202 Advanced Programming: Project Report Draft

> **Important:** This is a draft structure, not a verified account of work performed. Replace every bracketed placeholder, run and test the application yourself, add genuine screenshots, and ensure the final report follows the university's word limit and referencing rules. Confirm and follow your tutor's AI-use disclosure instructions.

## Cover information

- Student name: [Full name]
- Student ID: [Student ID]
- Module: B202 Advanced Programming
- Project title: Student Management System
- Git repository: [Insert repository URL]
- Video demonstration: [Insert video URL]

## 1. Introduction

The Student Management System is a console-based Java application intended to support the basic administration of student records. It allows an operator to create, view, search, update and delete student information. It also stores course details and marks, then calculates a grade from the entered mark.

The project objective is to develop a runnable application that demonstrates object-oriented programming principles through a practical management task. The system uses a menu-driven interface so that the operator can select an operation and receive clear feedback.

**Project scope:** [Explain the intended users, the problem being addressed and any limits of the application.]

## 2. System Architecture

The application is organised into separate packages:

- `model`: represents people and student records.
- `repository`: defines record-storage operations and implements CSV persistence.
- `service`: applies student-management rules and calculates grades.
- `util`: handles console input and validation.
- `Main`: displays the menu and coordinates user actions.

The `StudentRepository` interface separates the service layer from the storage implementation. The current implementation uses a CSV file at `data/students.csv`; no database or external API is required.

**Architecture diagram:** [Insert a diagram created and checked by the student.]

## 3. Implementation

The application is written in Java and uses a menu-driven console interface. The operator can add a student by entering an ID, name, email, course and mark. The application checks required fields, validates the email format and restricts marks to the range 0–100.

Student records are stored in a CSV file. When the application starts, it loads the records from that file. Additions, updates and deletions are written back to the file so that records remain available after the program closes.

The implementation separates user interaction, business rules, data models and persistence. This structure makes the code easier to inspect and maintain.

**Development process:** [Describe the actual steps you followed, tools used, important decisions and changes made.]

## 4. Object-Oriented Programming

- **Encapsulation:** Fields in `Person` and `Student` are private. Controlled methods provide access and validation.
- **Inheritance:** `Student` extends `Person`, reusing identity, name and email properties.
- **Abstraction:** `Person` is abstract, while `StudentRepository` defines storage operations without exposing their implementation.
- **Polymorphism:** The application uses the `StudentRepository` interface and supplies a `CsvStudentRepository` implementation.

**Critical evaluation:** [Explain why these choices suit the project, what limitations they create and what alternative design could be considered.]

## 5. Results and Testing

Insert genuine screenshots from your own execution and explain what each one demonstrates.

| Test | Input or action | Expected result | Actual result |
|---|---|---|---|
| Add student | Enter a new unique ID and valid details | Record is saved | [Record result] |
| Duplicate ID | Add an existing ID | Duplicate is rejected | [Record result] |
| View records | Select view all | Saved records are displayed | [Record result] |
| Search | Enter an existing ID | Matching student is displayed | [Record result] |
| Update | Change a student's details | Updated record is saved | [Record result] |
| Delete | Delete an existing ID | Record is removed | [Record result] |
| Invalid marks | Enter a value below 0 or above 100 | Input is rejected | [Record result] |
| Persistence | Close and restart the application | Existing records remain | [Record result] |

**Screenshots:** [Insert labelled screenshots and discuss the evidence. Do not claim tests passed unless you ran them.]

## 6. Challenges and Solutions

[Describe challenges actually encountered during development. For each one, explain the cause, the options considered, the solution implemented and whether the solution was effective.]

Potential areas to investigate include input validation, CSV parsing, duplicate identifiers and preserving records between application sessions. Only describe these as challenges if they occurred during your own work.

## 7. Conclusion and Future Work

[Summarise the verified outcomes and state whether each project objective was achieved, supported by test evidence.]

Possible future improvements include role-based access, a graphical user interface, database integration, export facilities and more detailed academic reporting. These are proposed extensions, not features of the current implementation.

## References

[Add every external source actually consulted, formatted in the Harvard style required by the university.]
