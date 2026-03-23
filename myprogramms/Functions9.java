package myprogramms;

import java.util.Scanner;

public class Functions9 {
    public static boolean isEligiableToVote(int age) {
        if (age > 18) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        if (isEligiableToVote(age)) {
            System.out.println("Eligiable to vote.");
        } else {
            System.out.println("Not eligiable to vote.");
        }

        sc.close();
    }
}
