package com.capgemini.training.controlflowlevel2;

import java.util.Scanner;

/**
 * Prints all the multiples of a number below 100 using a while loop.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class MultiplesBelowHundredWhile {
    private static final int LIMIT = 100;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer less than 100: ");
        int number = scanner.nextInt();

        if (number > 0 && number < LIMIT) {
            System.out.println("The multiples of " + number + " below " + LIMIT + " are:");
            int counter = LIMIT - 1;
            while (counter >= 1) {
                if (counter % number == 0) {
                    System.out.println(counter);
                }
                counter--;
            }
        } else {
            System.out.println("The number " + number + " must be a positive integer less than " + LIMIT);
        }
    }
}
