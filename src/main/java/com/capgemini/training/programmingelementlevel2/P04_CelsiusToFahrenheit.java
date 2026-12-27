package com.capgemini.training.programmingelementlevel2;

import java.util.Scanner;

/**
 * Converts a temperature from Celsius to Fahrenheit.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class P04_CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter temperature in celsius: ");
        double celsius = scanner.nextDouble();

        double fahrenheitResult = (celsius * 9 / 5) + 32;

        System.out.println("The " + celsius + " celsius is " + fahrenheitResult + " fahrenheit");
    }
}
