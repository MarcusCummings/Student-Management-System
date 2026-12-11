package com.gisma.sms.model;

import com.gisma.sms.service.GradeCalculator;

public class Student extends Person {
    private String course;
    private double marks;

    public Student(String id, String name, String email, String course, double marks) {
        super(id, name, email);
        setCourse(course);
        setMarks(marks);
    }

    public String getCourse() { return course; }
    public double getMarks() { return marks; }
    public String getGrade() { return GradeCalculator.calculateGrade(marks); }

    public void setCourse(String course) {
        this.course = requireText(course, "Course");
    }

    public void setMarks(double marks) {
        if (marks < 0 || marks > 100 || Double.isNaN(marks)) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }
        this.marks = marks;
    }
}
