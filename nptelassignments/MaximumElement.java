package nptelassignments;

import java.util.Scanner;

public class MaximumElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // take input form user for size of an array
        System.out.println("Enter how many numbers you want to input: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        
        // take input for array elements
        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
       
        int max = arr[0]; // assume first element is max

        // find maximum
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // print result outside loop
        System.out.println("The maximum is: " + max);

        sc.close();
    }
}
