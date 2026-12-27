package com.capgemini.training.controlflowlevel1;

import java.util.Scanner;

/**
 * Adds the numbers entered by the user until the user enters 0 or a negative number.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class SumUntilZeroOrNegative {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double total = 0.0;

        while (true) {
            System.out.print("Enter a number (0 or negative to stop): ");
            double userNumber = scanner.nextDouble();

            if (userNumber <= 0) {
                break;
            }
            total += userNumber;
        }

        System.out.println("The total is " + total);
    }
}
