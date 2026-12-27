package com.capgemini.training.arrayslevel2;

import java.util.Scanner;

/**
 * Finds the BMI and weight status of each person in a team using arrays.
 *
 * @author Aarshiya
 * @since 25-12-2026
 */
public class BmiArrays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of persons: ");
        int number = scanner.nextInt();

        double[] weight = new double[number];
        double[] height = new double[number];
        double[] bmi = new double[number];
        String[] status = new String[number];

        for (int i = 0; i < number; i++) {
            System.out.print("Enter weight in kg of person " + (i + 1) + ": ");
            weight[i] = scanner.nextDouble();
            System.out.print("Enter height in cm of person " + (i + 1) + ": ");
            height[i] = scanner.nextDouble();

            if (weight[i] <= 0 || height[i] <= 0) {
                System.out.println("Please enter positive values");
                i--;
            }
        }

        for (int i = 0; i < number; i++) {
            double heightInMeters = height[i] / 100;
            bmi[i] = weight[i] / (heightInMeters * heightInMeters);

            if (bmi[i] <= 18.4) {
                status[i] = "Underweight";
            } else if (bmi[i] <= 24.9) {
                status[i] = "Normal";
            } else if (bmi[i] < 40.0) {
                status[i] = "Overweight";
            } else {
                status[i] = "Obese";
            }
        }

        for (int i = 0; i < number; i++) {
            System.out.println("Person " + (i + 1) + ": Height = " + height[i] + " cm, Weight = " + weight[i]
                    + " kg, BMI = " + bmi[i] + ", Status = " + status[i]);
        }
    }
}
