package myprogramms;

import java.util.Scanner;

public class Bits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int oper = sc.nextInt();
        int n = 5;
        int pos = 1;

        int bitMask = 1 << pos;
        if (oper == 1) {
            // set
            int newNumber = bitMask | n;
            System.out.println(newNumber);
        } else {
            int newBitMask = ~(bitMask);
            int newNumber = newBitMask & n;
            System.out.println(newNumber);
        }
        // int bitMask = 1 << pos;
        // int notBitMask = ~(bitMask);
        // if ((bitMask & n) == 0) {
        // System.out.println("Bit was zero.");
        // } else {
        // System.out.println("Bit was one.");
        // }
        // int newNumber = bitMask | n;
        // int newNumber = notBitMask & n;
        // System.out.println(newNumber);

        sc.close();
    }

}
