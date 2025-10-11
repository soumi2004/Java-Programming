package nptelassignments;

import java.util.Scanner;

class Calculator {

    // Public method to add two integers
    public int add(int a, int b) {
        return a + b;
    }

    // Private method to add three integers
    private int add(int a, int b, int c) {
        return a + b + c;
    }

    // Method inside the class to demonstrate private method usage
    public void showResults(int x, int y, int z) {
        int sumThree = add(x, y, z); // calling private add
        System.out.println("Sum of three numbers (private method): " + sumThree);
    }
}

public class w4_p5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();

        // Input for two numbers
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        // Using the public method
        int sumTwo = calc.add(num1, num2);
        System.out.println("Sum of two numbers (public method): " + sumTwo);

        // Input for three numbers
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        System.out.print("Enter third number: ");
        int c = sc.nextInt();

        // Using private add (through showResults method)
        calc.showResults(a, b, c);

        sc.close();
    }
}

    

