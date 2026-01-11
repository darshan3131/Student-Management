package com.example.studentmgmt;

import java.util.Arrays;
import java.util.List;


public class Student {

    private String id;           // Unique roll/admission number
    private String name;
    private int[] marks;         // Fixed: 5 subjects (Math, Science, English, Social, Hindi)

    // Constructor
    public Student(String id, String name, int[] marks) {
        if (marks == null || marks.length != 5) {
            throw new IllegalArgumentException("Marks array must contain exactly 5 subjects!");
        }
        this.id = id.trim();
        this.name = name.trim();
        this.marks = Arrays.copyOf(marks, marks.length); // defensive copy
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int[] getMarks() {
        return Arrays.copyOf(marks, marks.length); // defensive copy - prevents external change
    }

    // Setters (only name and marks can be updated)
    public void setName(String name) {
        this.name = name.trim();
    }

    public void setMarks(int[] newMarks) {
        if (newMarks == null || newMarks.length != 5) {
            throw new IllegalArgumentException("Marks must be exactly 5 subjects!");
        }
        this.marks = Arrays.copyOf(newMarks, newMarks.length);
    }

    public double calculateAverage() {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return (double) sum / marks.length;
    }


    public String getGrade() {
        double avg = calculateAverage();

        if (avg >= 90) return "A+";
        if (avg >= 80) return "A";
        if (avg >= 70) return "B";
        if (avg >= 60) return "C";
        if (avg >= 50) return "D";
        return "F";
    }


    @Override
    public String toString() {
        return String.format(
                "ID: %-10s | Name: %-20s | Avg: %-6.2f | Grade: %s | Marks: %s",
                id, name, calculateAverage(), getGrade(), Arrays.toString(marks)
        );
    }
}