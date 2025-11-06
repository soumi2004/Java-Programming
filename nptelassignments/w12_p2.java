package nptelassignments;

import java.util.Scanner;

public class w12_p2 {

    static class Calculator {

        // Method to add two integers
        public int add(int a, int b) {
            return a + b;
        }

        // Method to add three integers (overloaded)
        public int add(int x, int y, int z) {
            return x + y + z;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculator c = new Calculator();

        // --- First addition ---
        System.out.print("Enter the value of a: ");
        int a = sc.nextInt();
        System.out.print("Enter the value of b: ");
        int b = sc.nextInt();

        int sum1 = c.add(a, b);
        System.out.println("Sum of two numbers: " + sum1);

        // --- Second addition ---
        System.out.print("\nNow enter values for three numbers:\n");
        System.out.print("Enter the value of x: ");
        int x = sc.nextInt();
        System.out.print("Enter the value of y: ");
        int y = sc.nextInt();
        System.out.print("Enter the value of z: ");
        int z = sc.nextInt();

        int sum2 = c.add(x, y, z);
        System.out.println("Sum of three numbers: " + sum2);

        sc.close();
    }
}
