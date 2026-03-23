package myprogramms;

import java.util.Scanner;

public class TableofNumber {

    public static void printTable(int n) {

        System.out.println("Table of the number is: ");

        for (int i = 1; i <= 10; i++) {
            int result = n * i;
            System.out.println(n + "x" + i + "=" + result);

        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        printTable(n);

        sc.close();

    }
}
