package com.capgemini.training.programmingelementlevel1;

import java.util.Scanner;

public class P10_HeightConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your height in cm: ");
        double height = input.nextDouble();
        double totalInches = height / 2.54;
        int feet = (int) (totalInches / 12);
        double inches = totalInches % 12;
        System.out.println("Your Height in cm is " + height + " while in feet is " + feet + " and inches is " + inches);
        input.close();
    }
}
