package com.capgemini.training.controlflowlevel2;

import java.util.Scanner;

/**
 * Finds the greatest factor of a number other than the number itself using a while loop.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class GreatestFactorWhileLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number > 0) {
            int greatestFactor = 1;
            int counter = number - 1;
            while (counter >= 1) {
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }
                counter--;
            }
            System.out.println("The greatest factor of " + number + " besides itself is " + greatestFactor);
        } else {
            System.out.println("The number " + number + " is not a positive integer");
        }
    }
}
