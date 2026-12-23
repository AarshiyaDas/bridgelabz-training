package com.capgemini.training.controlflowlevel2;

import java.util.Scanner;

/**
 * Finds the power of a number using a while loop.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class PowerWhileLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int number = scanner.nextInt();
        System.out.print("Enter the power: ");
        int power = scanner.nextInt();

        if (number > 0 && power > 0) {
            long result = 1;
            int counter = 0;
            while (counter < power) {
                result = result * number;
                counter++;
            }
            System.out.println("The result of " + number + " raised to the power " + power + " is " + result);
        } else {
            System.out.println("Both the number and the power must be positive integers");
        }
    }
}
