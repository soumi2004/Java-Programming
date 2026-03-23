package myprogramms;

import java.util.Scanner;

public class Array4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of stringts: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] arr = new String[n];
        int totalLength = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter string " + (i + 1) + ": ");
            arr[i] = sc.nextLine();

            totalLength = totalLength + arr[i].length();
        }

        System.out.println("Cumulative length of all strings = " + totalLength);

        sc.close();

    }
}
