package nptelassignments;

import java.util.Scanner;

public class w6_p4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // take input from user
        System.out.print("Enter the value for num1: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the value for num2: ");
        int num2 = sc.nextInt();

        // try-catch-finally
        try{
            // Perform division and print result
            int result = num1/num2;
            System.out.println("Division Successful. ");
            System.out.println("Result is: "+result);

        } catch(ArithmeticException E){
            System.out.println("Cannot be devided by zero: ");
        } finally{
            // Print final message, runs always
            System.out.println("Program Ended");
        }

        sc.close();
    }
}
