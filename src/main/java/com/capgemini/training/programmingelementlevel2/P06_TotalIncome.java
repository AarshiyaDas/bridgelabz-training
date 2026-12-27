package com.capgemini.training.programmingelementlevel2;

import java.util.Scanner;

/**
 * Calculates the total income from salary and bonus.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class P06_TotalIncome {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter salary: ");
        double salary = scanner.nextDouble();
        System.out.print("Enter bonus: ");
        double bonus = scanner.nextDouble();

        double totalIncome = salary + bonus;

        System.out.println("The salary is INR " + salary + " and bonus is INR " + bonus
                + ". Hence Total Income is INR " + totalIncome);
    }
}
