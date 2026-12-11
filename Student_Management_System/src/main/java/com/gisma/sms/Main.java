package com.gisma.sms;

import com.gisma.sms.model.Student;
import com.gisma.sms.repository.CsvStudentRepository;
import com.gisma.sms.repository.StudentRepository;
import com.gisma.sms.service.StudentService;
import com.gisma.sms.util.InputHelper;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public class Main {
    private final StudentService studentService;
    private final InputHelper input;

    private Main(StudentService studentService, InputHelper input) {
        this.studentService = studentService;
        this.input = input;
    }

    public static void main(String[] args) {
        Path dataFile = Path.of("data", "students.csv");
        StudentRepository repository = new CsvStudentRepository(dataFile);
        StudentService service = new StudentService(repository);
        new Main(service, new InputHelper()).run();
    }

    private void run() {
        System.out.println("Welcome to Student Management System");
        boolean running = true;
        while (running) {
            printMenu();
            int choice = input.readInt("Enter your choice: ", 1, 7);
            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> viewStudents();
                    case 3 -> searchStudent();
                    case 4 -> updateStudent();
                    case 5 -> deleteStudent();
                    case 6 -> showAcademicReport();
                    case 7 -> {
                        running = false;
                        System.out.println("Thank you for using the system.");
                    }
                    default -> System.out.println("Invalid option.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println();
        }
        input.close();
    }

    private void printMenu() {
        System.out.println("""

                ============ MAIN MENU ============
                1. Add student
                2. View all students
                3. Search student by ID
                4. Update student
                5. Delete student
                6. View academic report
                7. Exit
                ===================================
                """);
    }

    private void addStudent() {
        String id = input.readNonBlank("Student ID: ");
        String name = input.readNonBlank("Full name: ");
        String email = input.readNonBlank("Email: ");
        String course = input.readNonBlank("Course: ");
        double marks = input.readDouble("Marks (0-100): ", 0, 100);
        Student student = new Student(id, name, email, course, marks);
        studentService.addStudent(student);
        System.out.println("Student added successfully.");
    }

    private void viewStudents() {
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        printStudents(students);
    }

    private void searchStudent() {
        String id = input.readNonBlank("Enter student ID: ");
        Optional<Student> result = studentService.findStudent(id);
        if (result.isPresent()) {
            printStudents(List.of(result.get()));
        } else {
            System.out.println("No student found with ID: " + id);
        }
    }

    private void updateStudent() {
        String id = input.readNonBlank("Enter student ID to update: ");
        Optional<Student> existing = studentService.findStudent(id);
        if (existing.isEmpty()) {
            System.out.println("Student not found.");
            return;
        }
        Student old = existing.get();
        System.out.println("Press Enter to keep the current value.");
        String name = input.readOptional("Full name [" + old.getName() + "]: ", old.getName());
        String email = input.readOptional("Email [" + old.getEmail() + "]: ", old.getEmail());
        String course = input.readOptional("Course [" + old.getCourse() + "]: ", old.getCourse());
        double marks = input.readOptionalDouble("Marks [" + old.getMarks() + "]: ", old.getMarks(), 0, 100);
        studentService.updateStudent(new Student(id, name, email, course, marks));
        System.out.println("Student updated successfully.");
    }

    private void deleteStudent() {
        String id = input.readNonBlank("Enter student ID to delete: ");
        if (studentService.deleteStudent(id)) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    private void showAcademicReport() {
        String id = input.readNonBlank("Enter student ID: ");
        Optional<Student> result = studentService.findStudent(id);
        if (result.isEmpty()) {
            System.out.println("Student not found.");
            return;
        }
        Student student = result.get();
        System.out.println("\n========== ACADEMIC REPORT ==========");
        System.out.println("Student ID : " + student.getId());
        System.out.println("Name       : " + student.getName());
        System.out.println("Course     : " + student.getCourse());
        System.out.printf("Marks      : %.2f/100%n", student.getMarks());
        System.out.println("Grade      : " + student.getGrade());
        System.out.println("=====================================");
    }

    private void printStudents(List<Student> students) {
        System.out.printf("%-12s %-22s %-28s %-18s %-8s %-6s%n",
                "ID", "NAME", "EMAIL", "COURSE", "MARKS", "GRADE");
        System.out.println("-".repeat(100));
        for (Student s : students) {
            System.out.printf("%-12s %-22s %-28s %-18s %-8.2f %-6s%n",
                    s.getId(), s.getName(), s.getEmail(), s.getCourse(), s.getMarks(), s.getGrade());
        }
    }
}
