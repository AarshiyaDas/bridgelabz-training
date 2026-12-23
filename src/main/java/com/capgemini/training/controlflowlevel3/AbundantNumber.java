package com.capgemini.training.controlflowlevel3;

import java.util.Scanner;

/**
 * Checks whether a number is an abundant number, where the sum of its divisors
 * is greater than the number itself.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class AbundantNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number > 0) {
            int sum = 0;
            for (int i = 1; i < number; i++) {
                if (number % i == 0) {
                    sum = sum + i;
                }
            }

            if (sum > number) {
                System.out.println("Abundant Number");
            } else {
                System.out.println("Not an Abundant Number");
            }
        } else {
            System.out.println("The number " + number + " is not a positive integer");
        }
    }
}
