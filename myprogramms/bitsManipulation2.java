package myprogramms;

import java.util.Scanner;

public class bitsManipulation2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number n: ");
        int n = sc.nextInt();

        System.out.print("Enter bit position to toogle: ");
        int pos = sc.nextInt();

        int result = n ^ (1 << pos);

        System.out.println("Number after toogling bit = " + result);

        sc.close();

    }
}
