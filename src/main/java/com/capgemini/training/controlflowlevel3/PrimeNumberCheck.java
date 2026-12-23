package com.capgemini.training.controlflowlevel3;

import java.util.Scanner;

/**
 * Checks whether a number is a prime number.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class PrimeNumberCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        // Prime numbers are checked only for numbers greater than 1
        boolean isPrime = number > 1;

        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                isPrime = false;
                break;
            }
        }

        if (isPrime) {
            System.out.println(number + " is a prime number");
        } else {
            System.out.println(number + " is not a prime number");
        }
    }
}
