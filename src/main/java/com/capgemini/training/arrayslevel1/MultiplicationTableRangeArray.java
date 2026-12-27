package com.capgemini.training.arrayslevel1;

import java.util.Scanner;

/**
 * Stores the multiplication table of a number from 6 to 9 in an array and prints it.
 *
 * @author Aarshiya
 * @since 25-12-2026
 */
public class MultiplicationTableRangeArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        int[] multiplicationResult = new int[4];
        for (int i = 6; i <= 9; i++) {
            multiplicationResult[i - 6] = number * i;
        }

        for (int i = 6; i <= 9; i++) {
            System.out.println(number + " * " + i + " = " + multiplicationResult[i - 6]);
        }
    }
}
