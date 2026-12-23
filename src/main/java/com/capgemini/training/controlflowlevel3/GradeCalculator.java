package com.capgemini.training.controlflowlevel3;

import java.util.Scanner;

/**
 * Takes marks of physics, chemistry and maths, then prints the average mark,
 * the grade and the remarks.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter marks in Physics: ");
        double physics = scanner.nextDouble();
        System.out.print("Enter marks in Chemistry: ");
        double chemistry = scanner.nextDouble();
        System.out.print("Enter marks in Maths: ");
        double maths = scanner.nextDouble();

        double averageMark = (physics + chemistry + maths) / 3;

        String grade;
        String remarks;
        if (averageMark >= 80) {
            grade = "A";
            remarks = "Level 4, above agency-normalized standards";
        } else if (averageMark >= 70) {
            grade = "B";
            remarks = "Level 3, at agency-normalized standards";
        } else if (averageMark >= 60) {
            grade = "C";
            remarks = "Level 2, below, but approaching agency-normalized standards";
        } else if (averageMark >= 50) {
            grade = "D";
            remarks = "Level 1, well below agency-normalized standards";
        } else if (averageMark >= 40) {
            grade = "E";
            remarks = "Level 1-, too below agency-normalized standards";
        } else {
            grade = "R";
            remarks = "Remedial standards";
        }

        System.out.println("The Average Mark is " + averageMark);
        System.out.println("The Grade is " + grade);
        System.out.println("Remarks: " + remarks);
    }
}
