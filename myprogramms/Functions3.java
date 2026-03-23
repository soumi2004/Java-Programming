package myprogramms;

import java.util.Scanner;

public class Functions3 {

    public static int calculateProduct(int a, int b) {

        int Product = a * b;
        return Product;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of a: ");
        int a = sc.nextInt();
        System.out.print("Enter the value of b: ");
        int b = sc.nextInt();

        int Product = calculateProduct(a, b);
        System.out.println("Product of two numbers: " + Product);

        sc.close();
    }
}
