package com.capgemini.training.controlflowlevel1;

import java.util.Scanner;

/**
 * Finds the sum of n natural numbers using a while loop and compares it with the formula.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class NaturalSumWhileLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        if (number > 0) {
            int formulaSum = number * (number + 1) / 2;

            int loopSum = 0;
            int counter = 1;
            while (counter <= number) {
                loopSum += counter;
                counter++;
            }

            System.out.println("The sum of " + number + " natural numbers using while loop is " + loopSum);
            System.out.println("The sum of " + number + " natural numbers using formula is " + formulaSum);

            if (loopSum == formulaSum) {
                System.out.println("Both results are correct");
            } else {
                System.out.println("The results do not match");
            }
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }
    }
}
