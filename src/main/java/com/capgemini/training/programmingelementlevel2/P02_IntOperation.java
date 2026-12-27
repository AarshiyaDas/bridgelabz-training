package com.capgemini.training.programmingelementlevel2;

import java.util.Scanner;

/**
 * Performs integer operations on a, b and c to show operator precedence.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class P02_IntOperation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a: ");
        int a = scanner.nextInt();
        System.out.print("Enter b: ");
        int b = scanner.nextInt();
        System.out.print("Enter c: ");
        int c = scanner.nextInt();

        // * / % are evaluated before + so these results show operator precedence
        int firstResult = a + b * c;
        int secondResult = a * b + c;
        int thirdResult = c + a / b;
        int fourthResult = a % b + c;

        System.out.println("The results of Int Operations are " + firstResult + ", "
                + secondResult + ", " + thirdResult + ", and " + fourthResult);
    }
}
