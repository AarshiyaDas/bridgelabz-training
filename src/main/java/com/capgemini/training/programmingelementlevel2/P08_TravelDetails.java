package com.capgemini.training.programmingelementlevel2;

import java.util.Scanner;

/**
 * Takes travel details from the user and prints the total distance and time taken.
 *
 * @author Aarshiya
 * @since 23-12-2026
 */
public class P08_TravelDetails {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter from city: ");
        String fromCity = scanner.nextLine();
        System.out.print("Enter via city: ");
        String viaCity = scanner.nextLine();
        System.out.print("Enter to city: ");
        String toCity = scanner.nextLine();

        System.out.print("Enter distance from " + fromCity + " to " + viaCity + " in miles: ");
        double fromToVia = scanner.nextDouble();
        System.out.print("Enter distance from " + viaCity + " to " + toCity + " in miles: ");
        double viaToFinalCity = scanner.nextDouble();

        System.out.print("Enter time taken (hours): ");
        int hours = scanner.nextInt();
        System.out.print("Enter time taken (minutes): ");
        int minutes = scanner.nextInt();

        double totalDistance = fromToVia + viaToFinalCity;

        System.out.println("The Total Distance travelled by " + name + " from " + fromCity
                + " to " + toCity + " via " + viaCity + " is " + totalDistance
                + " miles and the Total Time taken is " + hours + " hours " + minutes + " minutes");
    }
}
