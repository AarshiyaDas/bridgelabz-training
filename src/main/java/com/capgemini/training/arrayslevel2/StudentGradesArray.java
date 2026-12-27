package com.capgemini.training.arrayslevel2;

import java.util.Scanner;

/**
 * Computes the percentage and grade of students from their marks using arrays.
 *
 * @author Aarshiya
 * @since 25-12-2026
 */
public class StudentGradesArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int number = scanner.nextInt();

        double[] physics = new double[number];
        double[] chemistry = new double[number];
        double[] maths = new double[number];
        double[] percentage = new double[number];
        String[] grade = new String[number];

        for (int i = 0; i < number; i++) {
            System.out.print("Enter Physics marks of student " + (i + 1) + ": ");
            physics[i] = scanner.nextDouble();
            System.out.print("Enter Chemistry marks of student " + (i + 1) + ": ");
            chemistry[i] = scanner.nextDouble();
            System.out.print("Enter Maths marks of student " + (i + 1) + ": ");
            maths[i] = scanner.nextDouble();

            if (physics[i] < 0 || chemistry[i] < 0 || maths[i] < 0) {
                System.out.println("Please enter positive marks");
                i--;
            }
        }

        for (int i = 0; i < number; i++) {
            percentage[i] = (physics[i] + chemistry[i] + maths[i]) / 3;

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
            System.out.println("Student " + (i + 1) + ": Physics = " + physics[i] + ", Chemistry = " + chemistry[i]
                    + ", Maths = " + maths[i] + ", Percentage = " + percentage[i] + ", Grade = " + grade[i]);
        }
    }
}
