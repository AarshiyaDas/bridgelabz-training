package com.capgemini.training.controlflowlevel2;

import java.util.Scanner;

/**
 * Prints the factors of a number using a for loop.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class FactorsForLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number > 0) {
            System.out.println("The factors of " + number + " are:");
            for (int i = 1; i < number; i++) {
                if (number % i == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("The number " + number + " is not a positive integer");
        }
    }
}
