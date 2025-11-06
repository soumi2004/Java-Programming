package nptelassignments;

import java.util.Scanner;

public class w7_p5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        boolean hasUppercase = false;
        boolean hasDigit = false;
        boolean isLongEnough = password.length() >= 8;

        // loop through each character in password safely
        for (int i = 0; i < password.length(); i++) { // ✅ changed <= to <
            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)) {
                hasUppercase = true;
            }

            if (Character.isDigit(ch)) {
                hasDigit = true;
            }
        }

        // Check all conditions
        if (isLongEnough && hasUppercase && hasDigit) {
            System.out.println("Valid Password");
        } else {
            System.out.println("Invalid Password");
        }

        sc.close();
    }
}
