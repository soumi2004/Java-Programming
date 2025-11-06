package myprogramms;

import java.util.Scanner;

class Account {
    // private variable - accessible only within this class
    private int balance;

    // Setter method to set balance value
    public void setBalance(int balance) {
        this.balance = balance;
    }

    // Getter method to return balance value
    public int getBalance() {
        return balance;
    }
}

public class account {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create an object of Account
        Account acc = new Account();

        // Take balance input from user
        System.out.print("Enter your account balance: ");
        int bal = sc.nextInt();

        // Set the balance
        acc.setBalance(bal);

        // Print the balance using getter method
        System.out.println("Your account balance is: " + acc.getBalance());

        sc.close();
    }
}
