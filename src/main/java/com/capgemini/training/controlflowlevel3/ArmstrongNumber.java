package com.capgemini.training.controlflowlevel3;

import java.util.Scanner;

/**
 * Checks whether a number is an Armstrong number (sum of cubes of its digits
 * is equal to the number itself, for example 153 = 1^3 + 5^3 + 3^3).
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: get the number and set up sum and originalNumber
        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number > 0) {
            int sum = 0;
            int originalNumber = number;

            // Step 2: repeat till originalNumber becomes zero
            while (originalNumber != 0) {
                // Step 3: the last digit is the remainder of number % 10, add its cube to sum
                int digit = originalNumber % 10;
                sum = sum + digit * digit * digit;

                // Step 4: remove the last digit
                originalNumber = originalNumber / 10;
            }

            // Step 5: compare the sum of cubes with the original number
            if (sum == number) {
                System.out.println(number + " is an Armstrong Number");
            } else {
                System.out.println(number + " is not an Armstrong Number");
            }
        } else {
            System.out.println("The number " + number + " is not a positive integer");
        }
    }
}
