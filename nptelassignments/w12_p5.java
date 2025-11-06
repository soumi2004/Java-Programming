package nptelassignments;

import java.util.Scanner;

public class w12_p5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Take how many numbers user wants to enter
        System.out.print("Enter how many numbers: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Step 2: Take n numbers as input
        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Step 3: Initialize variables
        int sum = 0;
        int negativeCount = 0;

        // Step 4: Loop through array and calculate
        for (int number : arr) {
            if (number > 0) {
                sum += number; // add positive numbers
            } else if (number < 0) {
                negativeCount++; // count negative numbers
            }
        }

        // Step 5: Print results
        System.out.println("Sum of positive numbers: " + sum);
        System.out.println("Count of negative numbers: " + negativeCount);

        sc.close();
    }
}
