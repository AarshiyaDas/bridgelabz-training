package com.capgemini.training.controlflowlevel1;

import java.util.Scanner;

/**
 * Checks whether a number is positive, negative or zero.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class NumberSignCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        if (number > 0) {
            System.out.println("positive");
        } else if (number < 0) {
            System.out.println("negative");
        } else {
            System.out.println("zero");
        }
    }
}
