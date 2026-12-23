package com.capgemini.training.programmingelementlevel2;

import java.util.Scanner;

/**
 * Calculates simple interest from principal, rate and time.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class P11_SimpleInterest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter principal: ");
        double principal = scanner.nextDouble();
        System.out.print("Enter rate: ");
        double rate = scanner.nextDouble();
        System.out.print("Enter time: ");
        double time = scanner.nextDouble();

        double simpleInterest = principal * rate * time / 100;

        System.out.println("The Simple Interest is " + simpleInterest + " for Principal "
                + principal + ", Rate of Interest " + rate + " and Time " + time);
    }
}
