package com.example.studentmgmt;

import java.util.Scanner;
import java.util.List;
import java.util.Arrays;

public class StudentApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        boolean running = true;

        System.out.println("=====================================");
        System.out.println("   Student Management System (Console)   ");
        System.out.println("=====================================");

        while (running) {
            printMenu();

            System.out.print("Enter choice (1-6): ");
            int choice = getValidInt(sc);

            switch (choice) {
                case 1 -> addStudent(sc, manager);
                case 2 -> viewAllStudents(manager);
                case 3 -> updateStudent(sc, manager);
                case 4 -> deleteStudent(sc, manager);
                case 5 -> searchStudent(sc, manager);
                case 6 -> {
                    System.out.println("\nThank you for using Student Management System!");
                    running = false;
                }
                default -> System.out.println("Invalid choice! Please select 1-6.");
            }
            System.out.println("-------------------------------------");
        }

        sc.close();
    }

    private static void printMenu() {
        System.out.println("\nMenu:");
        System.out.println("1. Add New Student");
        System.out.println("2. View All Students");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Search Student by ID");
        System.out.println("6. Exit");
    }

    private static int getValidInt(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Enter a number: ");
            }
        }
    }

    private static void addStudent(Scanner sc, StudentManager manager) {
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine().trim();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine().trim();

        int[] marks = new int[5];
        String[] subjects = {"Math", "Science", "English", "Social", "Hindi"};

        System.out.println("Enter marks for 5 subjects (0-100):");
        for (int i = 0; i < 5; i++) {
            System.out.print(subjects[i] + ": ");
            while (true) {
                try {
                    int mark = Integer.parseInt(sc.nextLine().trim());
                    if (mark < 0 || mark > 100) {
                        System.out.print("Invalid! Enter 0-100: ");
                        continue;
                    }
                    marks[i] = mark;
                    break;
                } catch (NumberFormatException e) {
                    System.out.print("Invalid number! Try again: ");
                }
            }
        }

        Student student = new Student(id, name, marks);
        manager.addStudent(student);
    }

    private static void viewAllStudents(StudentManager manager) {
        List<Student> all = manager.getAllStudents();
        if (all.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }

        System.out.println("\nAll Students:");
        System.out.println("-------------------------------------------------------------");
        System.out.println("ID          Name                  Avg     Grade    Marks");
        System.out.println("-------------------------------------------------------------");

        for (Student s : all) {
            System.out.printf("%-12s %-20s %-7.2f  %-6s  %s%n",
                    s.getId(), s.getName(), s.calculateAverage(), s.getGrade(),
                    Arrays.toString(s.getMarks()));
        }
    }

    private static void updateStudent(Scanner sc, StudentManager manager) {
        System.out.print("Enter Student ID to update: ");
        String id = sc.nextLine().trim();

        Student student = manager.getStudentById(id);
        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("New name (leave empty to keep current): ");
        String newName = sc.nextLine().trim();
        if (!newName.isEmpty()) {
            student.setName(newName);
        }

        System.out.print("Update marks? (y/n): ");
        if (sc.nextLine().trim().equalsIgnoreCase("y")) {
            int[] newMarks = new int[5];
            String[] subjects = {"Math", "Science", "English", "Social", "Hindi"};
            System.out.println("Enter new marks:");
            for (int i = 0; i < 5; i++) {
                System.out.print(subjects[i] + ": ");
                newMarks[i] = getValidInt(sc);
            }
            student.setMarks(newMarks);
        }

        System.out.println("Student updated!");
    }

    private static void deleteStudent(Scanner sc, StudentManager manager) {
        System.out.print("Enter Student ID to delete: ");
        String id = sc.nextLine().trim();

        if (manager.deleteStudent(id)) {
            System.out.println("Deletion successful.");
        }
    }

    private static void searchStudent(Scanner sc, StudentManager manager) {
        System.out.print("Enter Student ID to search: ");
        String id = sc.nextLine().trim();

        Student s = manager.getStudentById(id);
        if (s == null) {
            System.out.println("Student not found!");
        } else {
            System.out.println("\nStudent Details:");
            System.out.println(s);
        }
    }
}