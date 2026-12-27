package com.capgemini.training.controlflowlevel1;

import java.util.Scanner;

/**
 * Counts down from the user input value to 1 using a for loop.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class RocketCountdownFor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the countdown value: ");
        int countdownStart = scanner.nextInt();

        for (int counter = countdownStart; counter >= 1; counter--) {
            System.out.println(counter);
        }
    }
}
