package com.capgemini.training.controlflowlevel3;

import java.util.Scanner;

/**
 * Checks whether a number is a Harshad number, which is divisible by the sum of its digits.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class HarshadNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number > 0) {
            int sum = 0;
            int remainingNumber = number;
            while (remainingNumber != 0) {
                sum = sum + remainingNumber % 10;
                remainingNumber = remainingNumber / 10;
            }

            if (number % sum == 0) {
                System.out.println("Harshad Number");
            } else {
                System.out.println("Not a Harshad Number");
            }
        } else {
            System.out.println("The number " + number + " is not a positive integer");
        }
    }
}
