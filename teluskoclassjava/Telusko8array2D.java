package teluskoclassjava;

import java.util.Scanner;

public class Telusko8array2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter the column of array:");
        int column = sc.nextInt();

        int numbers[][] = new int[rows][column];

        // input
        System.out.print("Enter the elements of array: ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < column; j++) {
                numbers[i][j] = sc.nextInt();
            }
        }
        // 2D array
        // System.out.println("2D array: ");
        // for (int i = 0; i < rows; i++) {
        // for (int j = 0; j < column; j++) {
        // System.out.print(numbers[i][j] + " ");
        // }
        // System.out.println();
        // }

        // 2D array enhanced for loop
        for (int n[] : numbers) {
            for (int m : n) {
                System.out.print(m + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
