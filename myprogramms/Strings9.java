package myprogramms;

import java.util.Scanner;

public class Strings9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first string: ");
        StringBuilder sb1 = new StringBuilder(sc.nextLine());

        System.out.print("Enter the second String: ");
        StringBuilder sb2 = new StringBuilder(sc.nextLine());

        // convert StringBuilder into String
        String s1 = sb1.toString();
        String s2 = sb2.toString();

        if (s1.equals(s2)) {
            System.out.println("Strings are equal. ");
        } else {
            System.out.println("Strings are not equal.");
        }

        sc.close();

    }
}
