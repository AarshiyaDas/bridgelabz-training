package com.capgemini.training.controlflowlevel3;

import java.util.Scanner;

/**
 * Counts the number of digits in an integer.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class DigitCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();

        int count = 0;
        int remainingNumber = number;
        while (remainingNumber != 0) {
            remainingNumber = remainingNumber / 10;
            count++;
        }

        System.out.println("The number of digits in " + number + " is " + count);
    }
}
