package myprogramms;

import java.util.Scanner;

public class functions11 {

    public static int findGCD(int a, int b) {
        while ((b != 0)) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int x = sc.nextInt();

        System.out.print("Enter the second number: ");
        int y = sc.nextInt();

        int gcd = findGCD(x, y);
        System.out.print("   GCD = " + gcd);

        sc.close();

    }
}
