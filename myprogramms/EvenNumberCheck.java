package myprogramms;

import java.util.Scanner;

public class EvenNumberCheck {
    public static boolean isEven(int n) {
        if (n % 2 == 0) {
            return true; // Even
        } else {
            return false; // Odd
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (isEven(n)) {
            System.out.print(n + " is an Even number: ");
        } else {
            System.out.print(n + " is an Odd number: ");
        }
        sc.close();
    }
}
