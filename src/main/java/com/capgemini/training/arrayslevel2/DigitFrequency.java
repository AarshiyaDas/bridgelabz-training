package com.capgemini.training.arrayslevel2;

import java.util.Scanner;

/**
 * Finds the frequency of each digit in a number using an array.
 *
 * @author Aarshiya
 * @since 25-12-2026
 */
public class DigitFrequency {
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
        for (int i = 0; i < count; i++) {
            digits[i] = remainingNumber % 10;
            remainingNumber = remainingNumber / 10;
        }

        int[] frequency = new int[10];
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }

        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println("Frequency of digit " + i + " is " + frequency[i]);
            }
        }
    }
}
