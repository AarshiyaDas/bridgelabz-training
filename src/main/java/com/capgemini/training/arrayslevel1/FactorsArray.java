package com.capgemini.training.arrayslevel1;

import java.util.Scanner;

/**
 * Finds the factors of a number and stores them in an array that grows when it is full.
 *
 * @author Aarshiya
 * @since 25-12-2026
 */
public class FactorsArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("The number " + number + " is not a positive integer");
            return;
        }

        int maxFactor = 10;
        int[] factors = new int[maxFactor];
        int index = 0;

        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                if (index == maxFactor) {
                    maxFactor = maxFactor * 2;
                    int[] temp = new int[maxFactor];
                    for (int j = 0; j < index; j++) {
                        temp[j] = factors[j];
                    }
                    factors = temp;
                }
                factors[index] = i;
                index++;
            }
        }

        System.out.println("The factors of " + number + " are:");
        for (int i = 0; i < index; i++) {
            System.out.println(factors[i]);
        }
    }
}
