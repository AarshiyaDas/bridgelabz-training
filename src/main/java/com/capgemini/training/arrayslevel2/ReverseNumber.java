package com.capgemini.training.arrayslevel2;

import java.util.Scanner;

/**
 * Reverses a number by storing its digits in an array.
 *
 * @author Aarshiya
 * @since 25-12-2026
 */
public class ReverseNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("The number " + number + " is not a positive number");
            return;
        }

        int count = 0;
        int remainingNumber = number;
        while (remainingNumber != 0) {
            remainingNumber = remainingNumber / 10;
            count++;
        }

        int[] digits = new int[count];
        remainingNumber = number;
        for (int i = count - 1; i >= 0; i--) {
            digits[i] = remainingNumber % 10;
            remainingNumber = remainingNumber / 10;
        }

        int[] reversedDigits = new int[count];
        for (int i = 0; i < count; i++) {
            reversedDigits[i] = digits[count - 1 - i];
        }

        System.out.print("The reverse of " + number + " is ");
        for (int i = 0; i < count; i++) {
            System.out.print(reversedDigits[i]);
        }
        System.out.println();
    }
}
