package myprogramms;

import java.util.Scanner;

public class Array1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of names: ");
        int size = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        String[] names = new String[size];

        // input
        for (int i = 0; i < size; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            names[i] = sc.nextLine();
        }

        // output
        System.out.println("\nNames entered:");
        for (int i = 0; i < names.length; i++) {
            System.out.println("Name " + (i + 1) + " is: " + names[i]);
        }

        sc.close();
    }
}
