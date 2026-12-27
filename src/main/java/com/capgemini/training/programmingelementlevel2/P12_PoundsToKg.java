package com.capgemini.training.programmingelementlevel2;

import java.util.Scanner;

/**
 * Converts weight from pounds to kilograms.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class P12_PoundsToKg {
    private static final double POUNDS_PER_KG = 2.2;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double weightInPounds = scanner.nextDouble();

        double weightInKg = weightInPounds / POUNDS_PER_KG;

        System.out.println("The weight of the person in pound is " + weightInPounds
                + " and in kg is " + String.format("%.2f", weightInKg));
    }
}
