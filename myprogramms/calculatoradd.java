package myprogramms;

import java.util.Scanner;

class Calculator {

    // Public method: adds two integers
    public int add(int a, int b) {
        int sum = a + b;
        return sum;
    }

    // Private method: adds three integers
    private int add(int a, int b, int c) {
        int sum = a + b + c;
        return sum;
    }

    // Method inside the class to call the private add method
    public void showThreeSum(int x, int y, int z) {
        int result = add(x, y, z); // calling private method
        System.out.println("Sum of three numbers (private method): " + result);
    }
}

public class calculatoradd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();

        // Take input for two numbers
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        // Call public add method
        int result1 = calc.add(num1, num2);
        System.out.println("Sum of two numbers (public method): " + result1);

        // Take input for three numbers
        System.out.print("Enter three numbers to add (separated by space): ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        // Call method that uses private add internally
        calc.showThreeSum(a, b, c);

        sc.close();
    }
}
