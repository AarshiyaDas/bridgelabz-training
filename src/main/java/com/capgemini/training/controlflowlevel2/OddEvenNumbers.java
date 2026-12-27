package com.capgemini.training.controlflowlevel2;

import java.util.Scanner;

/**
 * Prints whether each number from 1 to the entered number is odd or even.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class OddEvenNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        if (number > 0) {
            for (int i = 1; i <= number; i++) {
                if (i % 2 == 0) {
                    System.out.println(i + " is an even number");
                } else {
                    System.out.println(i + " is an odd number");
                }
            }
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }
    }
}
