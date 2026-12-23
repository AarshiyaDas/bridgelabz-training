package com.capgemini.training.controlflowlevel2;

import java.util.Scanner;

/**
 * Prints numbers up to the entered number using a for loop, replacing multiples of 3
 * with Fizz, multiples of 5 with Buzz and multiples of both with FizzBuzz.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class FizzBuzz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number > 0) {
            for (int i = 1; i <= number; i++) {
                if (i % 3 == 0 && i % 5 == 0) {
                    System.out.println("FizzBuzz");
                } else if (i % 3 == 0) {
                    System.out.println("Fizz");
                } else if (i % 5 == 0) {
                    System.out.println("Buzz");
                } else {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("The number " + number + " is not a positive integer");
        }
    }
}
