package myprogramms;

import java.util.Scanner;

public class Functions5 {
    public static void printAverage(int a, int b, int c) {
        double average = (a + b + c) / 3.0;
        System.out.print("Average = " + average);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int x = sc.nextInt();

        System.out.print("Enter second number: ");
        int y = sc.nextInt();

        System.out.print("Enter third number: ");
        int z = sc.nextInt();

        printAverage(x, y, z);

        sc.close();
    }
}
