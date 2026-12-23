package com.capgemini.training.controlflowlevel2;

import java.util.Scanner;

/**
 * Finds the bonus of an employee based on years of service.
 * A bonus of 5% is given when the years of service is more than 5.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class EmployeeBonus {
    private static final double BONUS_RATE = 0.05;
    private static final int MINIMUM_YEARS_FOR_BONUS = 5;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter salary: ");
        double salary = scanner.nextDouble();
        System.out.print("Enter years of service: ");
        int yearsOfService = scanner.nextInt();

        double bonus = 0;
        if (yearsOfService > MINIMUM_YEARS_FOR_BONUS) {
            bonus = salary * BONUS_RATE;
        }

        System.out.println("The bonus amount is " + bonus);
    }
}
