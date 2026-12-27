package com.capgemini.training.arrayslevel2;

import java.util.Scanner;

/**
 * Finds the bonus of 10 employees and the total bonus, old salary and new salary for Zara.
 *
 * @author Aarshiya
 * @since 25-12-2026
 */
public class EmployeeBonusArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] salary = new double[10];
        double[] yearsOfService = new double[10];
        double[] bonus = new double[10];
        double[] newSalary = new double[10];
        double totalBonus = 0;
        double totalOldSalary = 0;
        double totalNewSalary = 0;

        for (int i = 0; i < salary.length; i++) {
            System.out.print("Enter salary of employee " + (i + 1) + ": ");
            salary[i] = scanner.nextDouble();
            System.out.print("Enter years of service of employee " + (i + 1) + ": ");
            yearsOfService[i] = scanner.nextDouble();

            if (salary[i] <= 0 || yearsOfService[i] < 0) {
                System.out.println("Invalid salary or years of service, please enter again");
                i--;
            }
        }

        for (int i = 0; i < salary.length; i++) {
            if (yearsOfService[i] > 5) {
                bonus[i] = salary[i] * 0.05;
            } else {
                bonus[i] = salary[i] * 0.02;
            }
            newSalary[i] = salary[i] + bonus[i];

            totalBonus += bonus[i];
            totalOldSalary += salary[i];
            totalNewSalary += newSalary[i];
        }

        System.out.println("The total bonus payout is " + totalBonus);
        System.out.println("The total old salary is " + totalOldSalary);
        System.out.println("The total new salary is " + totalNewSalary);
    }
}
