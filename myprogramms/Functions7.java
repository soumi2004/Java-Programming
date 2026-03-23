package myprogramms;

import java.util.Scanner;

public class Functions7 {
    public static int findGreater(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int x = sc.nextInt();

        System.out.print("Enter the Second number: ");
        int y = sc.nextInt();

        int greater = findGreater(x, y);
        System.out.print("Greater Number = " + greater);

        sc.close();

    }
}
