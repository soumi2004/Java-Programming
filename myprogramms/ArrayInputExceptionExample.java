package myprogramms;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ArrayInputExceptionExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter how many numbers you want to store: ");
        int n = sc.nextInt();

        int numbers[] = new int[n];
        int sum = 0;

        try {
            System.out.println("Enter " + n + " integers Value: ");
            for (int i = 0; i < n; i++) {
                System.out.print("Enter value " + (i + 1) + ":");
                numbers[i] = sc.nextInt();
                sum += numbers[i];
            }
            System.out.println("Total sum of the array: " + sum);
        } catch (InputMismatchException e) {
            System.out.println("You entered bad data.");
        } finally {
            sc.close();
        }

    }
}
