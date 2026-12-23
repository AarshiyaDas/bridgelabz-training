package com.capgemini.training.controlflowlevel3;

import java.util.Scanner;

/**
 * A simple calculator that uses switch...case to pick the operation.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class SwitchCaseCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        double first = scanner.nextDouble();
        System.out.print("Enter the second number: ");
        double second = scanner.nextDouble();
        System.out.print("Enter the operator (+, -, *, /): ");
        String op = scanner.next();

        switch (op) {
            case "+":
                System.out.println(first + " + " + second + " = " + (first + second));
                break;
            case "-":
                System.out.println(first + " - " + second + " = " + (first - second));
                break;
            case "*":
                System.out.println(first + " * " + second + " = " + (first * second));
                break;
            case "/":
                if (second == 0) {
                    System.out.println("Cannot divide by zero");
                } else {
                    System.out.println(first + " / " + second + " = " + (first / second));
                }
                break;
            default:
                System.out.println("Invalid Operator");
        }
    }
}
