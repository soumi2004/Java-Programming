package myprogramms;

import java.util.Scanner;

public class EmailUsername {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        String username = " ";

        for (int i = 0; i < email.length(); i++) {
            char ch = email.charAt(i);

            if (ch == '@') {
                break;
            }
            username = username + ch;
        }

        System.out.println("Username = " + username);

        sc.close();

    }
}
