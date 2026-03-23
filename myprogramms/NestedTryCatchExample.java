package myprogramms;

import java.util.InputMismatchException;
import java.util.Scanner;

public class NestedTryCatchExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Outer try block
            System.out.print("Enter the first integer: ");
            int num1 = sc.nextInt();

            System.out.print("Enter the second integer: ");
            int num2 = sc.nextInt();

            try {
                // Inner try block
                int result = num1 / num2;
                System.out.println("Result of division: " + result);
            } catch (ArithmeticException e) {
                // Inner catch block - handles division by zero
                System.out.println("Error: Division by zero is not allowed.");
            }

        } catch (InputMismatchException e) {
            // Outer catch block - handles wrong input type
            System.out.println("Error: Please enter only integer values.");
        } catch (Exception e) {
            // Outer catch block - handles any other unexpected exception
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            sc.close(); // Always close scanner
            System.out.println("Program execution completed.");
        }
    }
}
