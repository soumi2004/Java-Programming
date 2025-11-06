package nptelassignments;

import java.util.Scanner;

public class w9_p1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] arr = new int[5][5]; // Step 1: Create a 5x5 array
        System.out.print("Enter the 5x5 binary matrix (only 0s and 1s):");

        // Step 2: Take input from user
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                arr[i][j] = sc.nextInt(); // Read each element

                // Step 3: Validate input (must be 0 or 1)
                if (arr[i][j] != 0 && arr[i][j] != 1) {
                    System.out.println("Invalid input! Only 0 and 1 are allowed.");
                    sc.close(); // close before exiting
                    return; // stop program
                }
            }
        }

        // Step 4: Flip the array elements (0 → 1 and 1 → 0)
        System.out.println("\nFlipped 5x5 Array:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                arr[i][j] = (arr[i][j] == 0) ? 1 : 0; // flip value
                System.out.print(arr[i][j]); // print without space for compact look
            }
            System.out.println(); // move to next line after each row
        }

        sc.close();
    }
}
