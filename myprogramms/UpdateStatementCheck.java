package myprogramms;

import java.util.Scanner;

public class UpdateStatementCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ask user for SQL statement
        System.out.println("Enter your SQL UPDATE statement:");
        String statement = sc.nextLine(); // Take full input line from user

        // Convert to uppercase for easy checking (case-insensitive)
        String upper = statement.trim().toUpperCase();

        // Check if it starts with UPDATE and contains SET and WHERE
        if (upper.startsWith("UPDATE") && upper.contains("SET") && upper.contains("WHERE")) {
            System.out.println("update statement ready");
        } else {
            System.out.println("invalid update statement");
        }

        sc.close();
    }
}
