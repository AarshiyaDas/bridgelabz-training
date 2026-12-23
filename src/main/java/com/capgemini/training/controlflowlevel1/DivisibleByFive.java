package com.capgemini.training.controlflowlevel1;

import java.util.Scanner;

/**
 * Checks if a number is divisible by 5.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class DivisibleByFive {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        boolean isDivisible = number % 5 == 0;

        System.out.println("Is the number " + number + " divisible by 5? " + isDivisible);
    }
}
