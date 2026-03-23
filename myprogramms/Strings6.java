package myprogramms;

import java.util.Scanner;

public class Strings6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string: ");
        String str = sc.nextLine();
        StringBuilder revese = new StringBuilder();

        // loop from last to index
        for (int i = str.length() - 1; i >= 0; i--) {
            revese.append(str.charAt(i));
        }

        System.out.println("Reverse string = " + revese.toString());
        sc.close();
    }
}
