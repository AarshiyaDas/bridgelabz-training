package com.capgemini.training.controlflowlevel1;

import java.util.Scanner;

/**
 * Checks if the first number is the smallest of three numbers.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class SmallestOfThree {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number1: ");
        int number1 = scanner.nextInt();
        System.out.print("Enter number2: ");
        int number2 = scanner.nextInt();
        System.out.print("Enter number3: ");
        int number3 = scanner.nextInt();

        boolean isFirstSmallest = number1 < number2 && number1 < number3;

        System.out.println("Is the first number the smallest? " + isFirstSmallest);
    }
}
