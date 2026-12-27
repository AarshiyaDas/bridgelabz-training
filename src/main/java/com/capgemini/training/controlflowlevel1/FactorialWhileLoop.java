package com.capgemini.training.controlflowlevel1;

import java.util.Scanner;

/**
 * Finds the factorial of a positive integer using a while loop.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class FactorialWhileLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number > 0) {
            long factorial = 1;
            int counter = 1;
            while (counter <= number) {
                factorial *= counter;
                counter++;
            }
            System.out.println("The factorial of " + number + " is " + factorial);
        } else {
            System.out.println("The number " + number + " is not a positive integer");
        }
    }
}
