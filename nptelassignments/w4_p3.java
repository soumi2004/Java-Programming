package nptelassignments;

import java.util.Scanner;

public class w4_p3 {

    static class Account {
        private int balance;

        public void setBalance(int b){
            balance = b;
        }
        public int getBalance(){
            return balance;
        
        }
    
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        System.err.print("Enter the balance: ");
        int b = sc.nextInt();

        Account acc = new Account();

        acc.setBalance(b);
        System.out.println("Account Balance is: " + acc.getBalance());
    
        sc.close();
    }

    
}
