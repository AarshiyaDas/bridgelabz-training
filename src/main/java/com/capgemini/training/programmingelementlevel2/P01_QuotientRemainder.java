package com.capgemini.training.programmingelementlevel2;

import java.util.Scanner;

/**
 * Takes two numbers and prints their quotient and remainder.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class P01_QuotientRemainder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number1: ");
        int number1 = scanner.nextInt();
        System.out.print("Enter number2: ");
        int number2 = scanner.nextInt();

        int quotient = number1 / number2;
        int remainder = number1 % number2;

        System.out.println("The Quotient is " + quotient + " and Reminder is " + remainder
                + " of two number " + number1 + " and " + number2);
    }
}
