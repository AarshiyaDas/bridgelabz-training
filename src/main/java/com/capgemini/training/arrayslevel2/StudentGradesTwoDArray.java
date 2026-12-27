package com.capgemini.training.arrayslevel2;

import java.util.Scanner;

/**
 * Computes the percentage and grade of students from their marks stored in a 2D array.
 *
 * @author Aarshiya
 * @since 25-12-2026
 */
public class StudentGradesTwoDArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int number = scanner.nextInt();

        double[][] marks = new double[number][3];
        double[] percentage = new double[number];
        String[] grade = new String[number];

        for (int i = 0; i < number; i++) {
            System.out.print("Enter Physics marks of student " + (i + 1) + ": ");
            marks[i][0] = scanner.nextDouble();
            System.out.print("Enter Chemistry marks of student " + (i + 1) + ": ");
            marks[i][1] = scanner.nextDouble();
            System.out.print("Enter Maths marks of student " + (i + 1) + ": ");
            marks[i][2] = scanner.nextDouble();

            if (marks[i][0] < 0 || marks[i][1] < 0 || marks[i][2] < 0) {
                System.out.println("Please enter positive marks");
                i--;
            }
        }

        for (int i = 0; i < number; i++) {
            percentage[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3;

            if (percentage[i] >= 80) {
                grade[i] = "A";
            } else if (percentage[i] >= 70) {
                grade[i] = "B";
            } else if (percentage[i] >= 60) {
                grade[i] = "C";
            } else if (percentage[i] >= 50) {
                grade[i] = "D";
            } else if (percentage[i] >= 40) {
                grade[i] = "E";
            } else {
                grade[i] = "R";
            }
        }

        for (int i = 0; i < number; i++) {
            System.out.println("Student " + (i + 1) + ": Physics = " + marks[i][0] + ", Chemistry = " + marks[i][1]
                    + ", Maths = " + marks[i][2] + ", Percentage = " + percentage[i] + ", Grade = " + grade[i]);
        }
    }
}
