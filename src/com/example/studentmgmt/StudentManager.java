package com.example.studentmgmt;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class StudentManager {

    private final List<Student> students = new ArrayList<>();

    /**
     * Add a new student (checks for duplicate ID)
     */
    public boolean addStudent(Student student) {
        if (student == null) return false;

        // Check if ID already exists
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(student.getId())) {
                System.out.println("Error: Student with ID " + student.getId() + " already exists!");
                return false;
            }
        }

        students.add(student);
        System.out.println("Student added successfully: " + student.getName());
        return true;
    }

    /**
     * Get student by ID (case-insensitive search)
     */
    public Student getStudentById(String id) {
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id.trim())) {
                return s;
            }
        }
        return null;
    }

    /**
     * Get all students (returns unmodifiable copy)
     */
    public List<Student> getAllStudents() {
        return Collections.unmodifiableList(students);
    }

    /**
     * Update existing student's name and/or marks
     */
    public boolean updateStudent(String id, String newName, int[] newMarks) {
        Student student = getStudentById(id);
        if (student == null) {
            System.out.println("Student with ID " + id + " not found!");
            return false;
        }

        if (newName != null && !newName.trim().isEmpty()) {
            student.setName(newName);
        }

        if (newMarks != null) {
            student.setMarks(newMarks);
        }

        System.out.println("Student updated successfully: " + student.getName());
        return true;
    }

    /**
     * Delete student by ID
     */
    public boolean deleteStudent(String id) {
        Student student = getStudentById(id);
        if (student == null) {
            System.out.println("Student with ID " + id + " not found!");
            return false;
        }

        students.remove(student);
        System.out.println("Student deleted: " + student.getName() + " (" + id + ")");
        return true;
    }
}