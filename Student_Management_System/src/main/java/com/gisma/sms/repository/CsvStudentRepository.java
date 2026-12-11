package com.gisma.sms.repository;

import com.gisma.sms.model.Student;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CsvStudentRepository implements StudentRepository {
    private final Path file;

    public CsvStudentRepository(Path file) {
        this.file = file;
        initialiseFile();
    }

    private void initialiseFile() {
        try {
            if (file.getParent() != null) Files.createDirectories(file.getParent());
            if (Files.notExists(file)) {
                Files.writeString(file, "id,name,email,course,marks\n", StandardCharsets.UTF_8,
                        StandardOpenOption.CREATE_NEW);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Could not initialise data file: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Student> findAll() {
        List<Student> students = new ArrayList<>();
        try {
            List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
            for (int i = 1; i < lines.size(); i++) {
                if (lines.get(i).isBlank()) continue;
                List<String> fields = parseCsvLine(lines.get(i));
                if (fields.size() != 5) continue;
                students.add(new Student(fields.get(0), fields.get(1), fields.get(2),
                        fields.get(3), Double.parseDouble(fields.get(4))));
            }
            return students;
        } catch (IOException | RuntimeException e) {
            throw new IllegalStateException("Could not read student records: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<Student> findById(String id) {
        return findAll().stream().filter(s -> s.getId().equalsIgnoreCase(id.trim())).findFirst();
    }

    @Override
    public void save(Student student) {
        List<Student> students = findAll();
        boolean replaced = false;
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equalsIgnoreCase(student.getId())) {
                students.set(i, student);
                replaced = true;
                break;
            }
        }
        if (!replaced) students.add(student);
        writeAll(students);
    }

    @Override
    public boolean deleteById(String id) {
        List<Student> students = findAll();
        boolean removed = students.removeIf(s -> s.getId().equalsIgnoreCase(id.trim()));
        if (removed) writeAll(students);
        return removed;
    }

    private void writeAll(List<Student> students) {
        StringBuilder content = new StringBuilder("id,name,email,course,marks\n");
        for (Student s : students) {
            content.append(csv(s.getId())).append(',')
                    .append(csv(s.getName())).append(',')
                    .append(csv(s.getEmail())).append(',')
                    .append(csv(s.getCourse())).append(',')
                    .append(s.getMarks()).append('\n');
        }
        try {
            Files.writeString(file, content, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            throw new IllegalStateException("Could not save student records: " + e.getMessage(), e);
        }
    }

    private String csv(String value) {
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    private List<String> parseCsvLine(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean quoted = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                if (quoted && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    current.append('"');
                    i++;
                } else quoted = !quoted;
            } else if (c == ',' && !quoted) {
                fields.add(current.toString());
                current.setLength(0);
            } else current.append(c);
        }
        fields.add(current.toString());
        return fields;
    }
}
