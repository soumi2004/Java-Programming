package teluskoclassjava;

import java.util.Scanner;

public class Telusko9array3D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of layers:");
        int layers = sc.nextInt();

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter number of columns:  ");
        int column = sc.nextInt();

        int[][][] numbers = new int[layers][rows][column];

        System.out.println("Enter elements of 3D array:");

        // Input
        for (int i = 0; i < layers; i++) {
            for (int j = 0; j < rows; j++) {
                for (int k = 0; k < column; k++) {
                    numbers[i][j][k] = sc.nextInt();
                }
            }
        }

        // Output
        System.out.println("\n3D Array Elements:");
        for (int i = 0; i < layers; i++) {
            System.out.println("Layer " + (i + 1) + ":");
            for (int j = 0; j < rows; j++) {
                for (int k = 0; k < column; k++) {
                    System.out.print(numbers[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }

        sc.close();

    }
}
