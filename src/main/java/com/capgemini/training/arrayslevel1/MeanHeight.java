package com.capgemini.training.arrayslevel1;

import java.util.Scanner;

/**
 * Finds the mean height of the 11 players of a football team.
 *
 * @author Aarshiya
 * @since 25-12-2026
 */
public class MeanHeight {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] heights = new double[11];
        double sum = 0;

        for (int i = 0; i < heights.length; i++) {
            System.out.print("Enter height of player " + (i + 1) + ": ");
            heights[i] = scanner.nextDouble();
            sum += heights[i];
        }

        double mean = sum / heights.length;
        System.out.println("The mean height of the football team is " + mean);
    }
}
