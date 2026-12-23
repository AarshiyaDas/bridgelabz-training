package com.capgemini.training.programmingelementlevel2;

import java.util.Scanner;

/**
 * Divides chocolates equally among children and finds the remaining chocolates.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class P10_DivideChocolates {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of chocolates: ");
        int numberOfChocolates = scanner.nextInt();
        System.out.print("Enter number of children: ");
        int numberOfChildren = scanner.nextInt();

        int chocolatesPerChild = numberOfChocolates / numberOfChildren;
        int remainingChocolates = numberOfChocolates % numberOfChildren;

        System.out.println("The number of chocolates each child gets is " + chocolatesPerChild
                + " and the number of remaining chocolates are " + remainingChocolates);
    }
}
