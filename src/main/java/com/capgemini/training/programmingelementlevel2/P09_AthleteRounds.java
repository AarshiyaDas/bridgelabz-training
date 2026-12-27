package com.capgemini.training.programmingelementlevel2;

import java.util.Scanner;

/**
 * Finds how many rounds of a triangular park an athlete must run to complete 5 km.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class P09_AthleteRounds {
    private static final double TARGET_DISTANCE_METERS = 5000;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter side1 in meters: ");
        double side1 = scanner.nextDouble();
        System.out.print("Enter side2 in meters: ");
        double side2 = scanner.nextDouble();
        System.out.print("Enter side3 in meters: ");
        double side3 = scanner.nextDouble();

        double perimeter = side1 + side2 + side3;
        double rounds = TARGET_DISTANCE_METERS / perimeter;

        System.out.println("The total number of rounds the athlete will run is " + rounds
                + " to complete 5 km");
    }
}
