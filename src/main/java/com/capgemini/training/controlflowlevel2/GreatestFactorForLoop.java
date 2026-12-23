package com.capgemini.training.controlflowlevel2;

import java.util.Scanner;

/**
 * Finds the greatest factor of a number other than the number itself using a for loop.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class GreatestFactorForLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number > 0) {
            int greatestFactor = 1;
            for (int i = number - 1; i >= 1; i--) {
                if (number % i == 0) {
                    greatestFactor = i;
                    break;
                }
            }
            System.out.println("The greatest factor of " + number + " besides itself is " + greatestFactor);
        } else {
            System.out.println("The number " + number + " is not a positive integer");
        }
    }
}
