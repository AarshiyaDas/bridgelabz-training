package com.capgemini.training.programmingelementlevel2;

import java.util.Scanner;

/**
 * Performs the same operations as IntOperation using double values.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class P03_DoubleOpt {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = scanner.nextDouble();
        System.out.print("Enter b: ");
        double b = scanner.nextDouble();
        System.out.print("Enter c: ");
        double c = scanner.nextDouble();

        double firstResult = a + b * c;
        double secondResult = a * b + c;
        double thirdResult = c + a / b;
        double fourthResult = a % b + c;

        System.out.println("The results of Double Operations are " + firstResult + ", "
                + secondResult + ", " + thirdResult + ", and " + fourthResult);
    }
}
