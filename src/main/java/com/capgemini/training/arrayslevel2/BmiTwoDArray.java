package com.capgemini.training.arrayslevel2;

import java.util.Scanner;

/**
 * Finds the BMI and weight status of each person using a 2D array for weight, height and BMI.
 *
 * @author Aarshiya
 * @since 25-12-2026
 */
public class BmiTwoDArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of persons: ");
        int number = scanner.nextInt();

        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        for (int i = 0; i < number; i++) {
            System.out.print("Enter weight in kg of person " + (i + 1) + ": ");
            personData[i][0] = scanner.nextDouble();
            System.out.print("Enter height in cm of person " + (i + 1) + ": ");
            personData[i][1] = scanner.nextDouble();

            if (personData[i][0] <= 0 || personData[i][1] <= 0) {
                System.out.println("Please enter positive values");
                i--;
            }
        }

        for (int i = 0; i < number; i++) {
            double heightInMeters = personData[i][1] / 100;
            personData[i][2] = personData[i][0] / (heightInMeters * heightInMeters);

            if (personData[i][2] <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (personData[i][2] <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (personData[i][2] < 40.0) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        for (int i = 0; i < number; i++) {
            System.out.println("Person " + (i + 1) + ": Height = " + personData[i][1] + " cm, Weight = "
                    + personData[i][0] + " kg, BMI = " + personData[i][2] + ", Status = " + weightStatus[i]);
        }
    }
}
