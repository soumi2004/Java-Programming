package myprogramms;

import java.util.Scanner;

public class Array2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        // input
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element" + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }
        // Assume first element as max and min
        int max = arr[0];
        int min = arr[0];

        // Find max and min
        for (int i = 1; i < size; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        // Output
        System.out.println("Maximum number: " + max);
        System.out.println("Minimum number: " + min);

        sc.close();
    }
}
