package com.capgemini.training.controlflowlevel2;

import java.util.Scanner;

/**
 * Prints all the multiples of a number below 100 using a for loop that runs backward.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class MultiplesBelowHundredFor {
    private static final int LIMIT = 100;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer less than 100: ");
        int number = scanner.nextInt();

        if (number > 0 && number < LIMIT) {
            System.out.println("The multiples of " + number + " below " + LIMIT + " are:");
            for (int i = LIMIT - 1; i >= 1; i--) {
                if (i % number == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("The number " + number + " must be a positive integer less than " + LIMIT);
        }
    }
}
