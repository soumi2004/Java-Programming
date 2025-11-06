package myprogramms;

import java.util.Scanner;

public class MaxNumberinArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        // take input from user
        System.out.print("Enter how many numbers you want to input: ");
        int n = sc.nextInt();

        // create an array of size n
        int[] numbers = new int[n];

        System.err.print("Enter " + n + " numbers: ");
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        int max = numbers[0];

        // loop to find largest number
        for (int i = 1; i < n; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        System.out.print("The maximum number is:" + max);

        sc.close();

    }

}
