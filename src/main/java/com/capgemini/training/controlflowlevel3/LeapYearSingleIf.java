package com.capgemini.training.controlflowlevel3;

import java.util.Scanner;

/**
 * Checks whether a year is a leap year using a single if condition
 * with the logical operators && and ||.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class LeapYearSingleIf {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = scanner.nextInt();

        if (year < 1582) {
            System.out.println("The year must be 1582 or later (Gregorian calendar)");
        } else if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            System.out.println("Year " + year + " is a Leap Year");
        } else {
            System.out.println("Year " + year + " is not a Leap Year");
        }
    }
}
