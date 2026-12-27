package com.capgemini.training.controlflowlevel1;

import java.util.Scanner;

/**
 * Counts down from the user input value to 1 using a while loop.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class RocketCountdownWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the countdown value: ");
        int counter = scanner.nextInt();

        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }
    }
}
