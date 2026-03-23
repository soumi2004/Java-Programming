package myprogramms;

import java.util.Scanner;

public class Arrays2D {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int column = sc.nextInt();

        int[][] numbers = new int[rows][column];

        // input
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < column; j++) {
                numbers[i][j] = sc.nextInt();
            }
        }

        int x = sc.nextInt();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < column; j++) {
                // compare with x
                if (numbers[i][j] == x) {
                    System.out.println("x found at locations (" + i + " , " + j + ")");
                }
            }
            System.out.println();
        }

        sc.close();
    }
}
