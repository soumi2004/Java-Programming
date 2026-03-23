package myprogramms;

import java.util.Scanner;

public class PrimeNumberCheck {
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }

        // check prime or not
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                return false;// not prime
            }
        }
        return true; // prime
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (isPrime(n)) {
            System.out.println(n + " is a Prime Number");
        } else {
            System.out.println(n + " is not a Prime Number");
        }

        sc.close();
    }
}