package com.capgemini.training.controlflowlevel2;

import java.util.Scanner;

/**
 * Prints the multiplication table of a number from 6 to 9.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        for (int i = 6; i <= 9; i++) {
            System.out.println(number + " * " + i + " = " + (number * i));
        }
    }
}
