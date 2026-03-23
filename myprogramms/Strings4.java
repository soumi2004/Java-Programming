package myprogramms;

import java.util.Scanner;

public class Strings4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string: ");
        String original = sc.nextLine();

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < original.length(); i++) {
            char ch = original.charAt(i);

            if (ch == 'e') {
                sb.append('i');
            } else {
                sb.append(ch);
            }
        }

        System.out.println("Result = " + sb.toString());
        sc.close();

    }
}
