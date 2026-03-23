package myprogramms;

import java.util.Scanner;

public class Functions6 {
    public static void printOddSum(int n) {
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                sum = sum + i;
            }
        }
        System.out.print("Sum of odd numbers from 1 to " + n + " = " + sum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enetr the value of n: ");
        int n = sc.nextInt();

        printOddSum(n);
        sc.close();
    }
}
