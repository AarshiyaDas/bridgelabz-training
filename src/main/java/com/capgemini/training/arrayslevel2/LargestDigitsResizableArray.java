package com.capgemini.training.arrayslevel2;

import java.util.Scanner;

/**
 * Stores all digits of a number in an array that grows by 10 when full and finds the largest and second largest digit.
 *
 * @author Aarshiya
 * @since 25-12-2026
 */
public class LargestDigitsResizableArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        long number = scanner.nextLong();

        if (number <= 0) {
            System.out.println("The number " + number + " is not a positive number");
            return;
        }

        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;
        long remainingNumber = number;

        while (remainingNumber != 0) {
            if (index == maxDigit) {
                maxDigit = maxDigit + 10;
                int[] temp = new int[maxDigit];
                for (int i = 0; i < index; i++) {
                    temp[i] = digits[i];
                }
                digits = temp;
            }
            digits[index] = (int) (remainingNumber % 10);
            remainingNumber = remainingNumber / 10;
            index++;
        }

        int largest = 0;
        int secondLargest = 0;
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] < largest) {
                secondLargest = digits[i];
            }
        }

        System.out.println("The largest digit is " + largest);
        System.out.println("The second largest digit is " + secondLargest);
    }
}
