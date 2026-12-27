package com.capgemini.training.controlflowlevel1;

import java.util.Scanner;

/**
 * Adds the numbers entered by the user until the user enters 0.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class SumUntilZero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double total = 0.0;

        System.out.print("Enter a number (0 to stop): ");
        double userNumber = scanner.nextDouble();

        while (userNumber != 0) {
            total += userNumber;
            System.out.print("Enter a number (0 to stop): ");
            userNumber = scanner.nextDouble();
        }

        System.out.println("The total is " + total);
    }
}
