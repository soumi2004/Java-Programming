package myprogramms;

import java.util.Scanner;

public class ExceptionHandelling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // int dividend = sc.nextInt();
        // int divisor = sc.nextInt();
        int arr[] = new int[5];

        try {
            System.out.println("I am in first try block!!!");
            try {
                arr[6] = 10;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // try {
        // arr[6] = 10 / 0;
        // } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
        // System.out.println(e.getMessage());
        // }

        // try {
        // int result = dividend / divisor;
        // System.out.println("Your result is:" + result);
        // } catch (ArithmeticException e) {
        // System.out.println("Divisor can't be 0..");
        // }

        sc.close();
    }
}