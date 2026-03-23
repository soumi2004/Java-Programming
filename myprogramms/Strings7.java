package myprogramms;

import java.util.Scanner;

public class Strings7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of string: ");
        int n = sc.nextInt();
        sc.nextLine();

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter a string" + (i + 1) + ": ");
            String str = sc.nextLine();
            sb.append(str);

        }
        System.out.print("Cumlative length = " + sb.length());

        sc.close();

    }
}
