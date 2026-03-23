package myprogramms;

import java.util.Scanner;

public class Strings8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch != ' ') {
                sb.append(ch);
            }
        }
        System.out.print("String without spaces = " + sb.toString());

        sc.close();

    }
}
