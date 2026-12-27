package com.capgemini.training.arrayslevel1;

import java.util.Scanner;

/**
 * Stores the multiplication table of a number from 1 to 10 in an array and prints it.
 *
 * @author Aarshiya
 * @since 25-12-2026
 */
public class MultiplicationTableArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        int[] multiplicationTable = new int[10];
        for (int i = 1; i <= 10; i++) {
            multiplicationTable[i - 1] = number * i;
        }

        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " * " + i + " = " + multiplicationTable[i - 1]);
        }
    }
}
