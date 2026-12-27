package com.capgemini.training.controlflowlevel3;

import java.util.Scanner;

/**
 * Finds the BMI of a person and prints the weight status.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class BmiCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter weight in kg: ");
        double weight = scanner.nextDouble();
        System.out.print("Enter height in cm: ");
        double heightInCm = scanner.nextDouble();

        double heightInMeters = heightInCm / 100;
        double bmi = weight / (heightInMeters * heightInMeters);

        String status;
        if (bmi <= 18.4) {
            status = "Underweight";
        } else if (bmi <= 24.9) {
            status = "Normal";
        } else if (bmi < 40.0) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        System.out.println("The BMI is " + bmi + " kg/m^2");
        System.out.println("The weight status is " + status);
    }
}
