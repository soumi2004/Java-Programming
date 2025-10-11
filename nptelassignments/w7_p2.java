package nptelassignments;

import java.util.Scanner;

public class w7_p2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // number of elements to store
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        // create array of size n
        int[] arr = new int[n];

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // take the element to remove
        System.out.print("Enter the element to remove: ");
        int elementToRemove = sc.nextInt();

        // create a new array
        int[] result = new int[n];
        int index = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] != elementToRemove) {
                result[index] = arr[i];
                index++;
            }
        }

        // print the array after removing
        System.out.print("Array after removing " + elementToRemove + ": ");
        for (int i = 0; i < index; i++) {
            System.out.print(result[i] + " "); // ✅ use print not println
        }

        sc.close();
    }
}
