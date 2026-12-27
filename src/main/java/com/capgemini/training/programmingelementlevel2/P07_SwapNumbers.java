package com.capgemini.training.programmingelementlevel2;

import java.util.Scanner;

/**
 * Swaps two numbers using a temporary variable.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class P07_SwapNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number1: ");
        int number1 = scanner.nextInt();
        System.out.print("Enter number2: ");
        int number2 = scanner.nextInt();

        int temp = number1;
        number1 = number2;
        number2 = temp;

        System.out.println("The swapped numbers are " + number1 + " and " + number2);
    }
}
