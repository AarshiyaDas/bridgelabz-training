package com.capgemini.training.controlflowlevel1;

import java.util.Scanner;

/**
 * Checks whether a person can vote based on age.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class VotingEligibility {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = scanner.nextInt();

        if (age >= 18) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }
    }
}
