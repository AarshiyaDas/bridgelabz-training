package com.capgemini.training.controlflowlevel2;

import java.util.Scanner;

/**
 * Prints the factors of a number using a while loop.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class FactorsWhileLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number > 0) {
            System.out.println("The factors of " + number + " are:");
            int counter = 1;
            while (counter < number) {
                if (number % counter == 0) {
                    System.out.println(counter);
                }
                counter++;
            }
        } else {
            System.out.println("The number " + number + " is not a positive integer");
        }
    }
}
