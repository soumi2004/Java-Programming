package myprogramms;

import java.util.Scanner;

public class Strings5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        StringBuilder username = new StringBuilder();

        for (int i = 0; i < email.length(); i++) {
            char ch = email.charAt(i);

            if (ch == '@') {
                break;
            }
            username.append(ch);

        }

        System.out.println("Username = " + username.toString());

        sc.close();

    }
}
