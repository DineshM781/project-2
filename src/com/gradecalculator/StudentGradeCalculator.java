package com.gradecalculator;

import java.util.Scanner;

public class StudentGradeCalculator {

    private String studentName;
    private int numberOfSubjects;
    private int[] marks;
    private int totalMarks;
    private double averagePercentage;
    private String grade;
    private String status;
    private Scanner scanner;

    public StudentGradeCalculator() {
        scanner = new Scanner(System.in);
    }

    public void start() {
        inputStudentName();
        inputNumberOfSubjects();
        inputMarks();
        calculateTotal();
        calculateAverage();
        calculateGrade();
        calculateStatus();
        displayReport();
        scanner.close();
    }

    private void inputStudentName() {
        while (true) {
            System.out.print("Enter student's name: ");
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) {
                studentName = name;
                break;
            } else {
                System.out.println("Invalid input. Please enter a valid name.");
            }
        }
    }

    private void inputNumberOfSubjects() {
        while (true) {
            System.out.print("Enter number of subjects: ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Invalid input. Please enter a valid number.");
                continue;
            }
            try {
                int count = Integer.parseInt(input);
                if (count > 0) {
                    numberOfSubjects = count;
                    marks = new int[numberOfSubjects];
                    break;
                } else {
                    System.out.println("Number of subjects must be greater than 0.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    public void inputMarks() {
        for (int i = 0; i < numberOfSubjects; i++) {
            while (true) {
                System.out.print("Enter marks for Subject " + (i + 1) + " (0-100): ");
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) {
                    System.out.println("Invalid input. Please enter a valid number.");
                    continue;
                }
                try {
                    int mark = Integer.parseInt(input);
                    if (mark >= 0 && mark <= 100) {
                        marks[i] = mark;
                        break;
                    } else {
                        System.out.println("Invalid mark. Must be between 0 and 100.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a valid number.");
                }
            }
        }
    }

    public void calculateTotal() {
        totalMarks = 0;
        for (int i = 0; i < marks.length; i++) {
            totalMarks += marks[i];
        }
    }

    public void calculateAverage() {
        if (numberOfSubjects > 0) {
            averagePercentage = (double) totalMarks / numberOfSubjects;
        } else {
            averagePercentage = 0.0;
        }
    }

    public void calculateGrade() {
        if (averagePercentage >= 90) {
            grade = "A+";
        } else if (averagePercentage >= 80) {
            grade = "A";
        } else if (averagePercentage >= 70) {
            grade = "B";
        } else if (averagePercentage >= 60) {
            grade = "C";
        } else if (averagePercentage >= 50) {
            grade = "D";
        } else if (averagePercentage >= 40) {
            grade = "E";
        } else {
            grade = "F";
        }
    }

    public void calculateStatus() {
        status = "PASS";
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] < 40) {
                status = "FAIL";
                break;
            }
        }
    }

    public void displayReport() {
        System.out.println();
        System.out.println("========================================");
        System.out.println("        STUDENT GRADE REPORT");
        System.out.println("========================================");
        System.out.println();
        System.out.println("Student Name : " + studentName);
        System.out.println();
        System.out.println("Number of Subjects : " + numberOfSubjects);
        System.out.println();
        System.out.println("Subject Marks");
        System.out.println();
        for (int i = 0; i < numberOfSubjects; i++) {
            System.out.println("Subject " + (i + 1) + " : " + marks[i]);
        }
        System.out.println();
        System.out.println("----------------------------------------");
        System.out.println();
        System.out.println("Total Marks      : " + totalMarks);
        System.out.println();
        System.out.printf("Average          : %.2f %%%n", averagePercentage);
        System.out.println();
        System.out.println("Grade            : " + grade);
        System.out.println();
        System.out.println("Status           : " + status);
        System.out.println();
        System.out.println("========================================");
    }

    public static void main(String[] args) {
        StudentGradeCalculator calculator = new StudentGradeCalculator();
        calculator.start();
    }
}
