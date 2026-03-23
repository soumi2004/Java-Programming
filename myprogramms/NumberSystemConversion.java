package myprogramms;

import java.util.Scanner;

public class NumberSystemConversion {

    public static int decimalToBinary(int n) {
        int binary = 0;
        int place = 1;

        while (n > 0) {
            int remainder = n % 2;
            binary = binary + remainder * place;
            place = place * 10;
            n = n / 2;
        }
        return binary;
    }

    public static int binaryToDecimal(int n) {
        int decimal = 0;
        int power = 0;

        while (n > 0) {
            int lastDigit = n % 10;
            decimal = decimal + lastDigit * (int) Math.pow(2, power);
            power++;
            n = n / 10;
        }
        return decimal;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter decimal number:");
        int decimal = sc.nextInt();
        System.out.println("Binary = " + decimalToBinary(decimal));

        System.out.println("Enter binary number:");
        int binary = sc.nextInt();
        System.out.println("Decimal = " + binaryToDecimal(binary));

        sc.close();
    }
}