package com.capgemini.training.programmingelementlevel1;

import java.util.Scanner;

public class P16_Handshakes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();
        long handshakes = (long) numberOfStudents * (numberOfStudents - 1) / 2;
        System.out.println("The maximum number of possible handshakes is " + handshakes);
        input.close();
    }
}
