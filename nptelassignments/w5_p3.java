package nptelassignments;

import java.util.Scanner;

public class w5_p3 {
    public static void main(String[] args) {
        
// take input from user
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of a: ");
        int a = sc.nextInt();
        System.out.print("Enter the value of b: ");
        int b = sc.nextInt();

        int result;

        try {
            result = a/b;
            System.out.print(result);
        } catch(ArithmeticException e) {
           System.out.print("Exception caught: Division by zero.");
        }

        sc.close();
    }
}
