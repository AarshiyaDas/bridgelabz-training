package com.capgemini.training.arrayslevel1;

import java.util.Scanner;

/**
 * Stores up to 10 numbers in an array until the user enters 0 or a negative number and prints their sum.
 *
 * @author Aarshiya
 * @since 25-12-2026
 */
public class SumUntilZeroArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] numbers = new double[10];
        double total = 0.0;
        int index = 0;

        while (true) {
            if (index == numbers.length) {
                break;
            }
            System.out.print("Enter a number (0 or negative to stop): ");
            double entry = scanner.nextDouble();
            if (entry <= 0) {
                break;
            }
            numbers[index] = entry;
            index++;
        }

        System.out.println("The numbers entered are:");
        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
            total += numbers[i];
        }
        System.out.println("The total is " + total);
    }
}
