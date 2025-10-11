package nptelassignments;

import java.util.Scanner;

public class w6_p1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        // take input from user
        
        System.out.print("Enter the input for num1: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the input for num2: ");
        int num2 = sc.nextInt();


        try{
            int result;
            result = num1/num2;
            System.out.println("Result is: "+result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }


        sc.close();
    }
    
}
