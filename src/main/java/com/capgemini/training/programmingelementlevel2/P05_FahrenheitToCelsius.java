package com.capgemini.training.programmingelementlevel2;

import java.util.Scanner;

/**
 * Converts a temperature from Fahrenheit to Celsius.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class P05_FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter temperature in fahrenheit: ");
        double fahrenheit = scanner.nextDouble();

        double celsiusResult = (fahrenheit - 32) * 5 / 9;

        System.out.println("The " + fahrenheit + " fahrenheit is " + celsiusResult + " celsius");
    }
}
