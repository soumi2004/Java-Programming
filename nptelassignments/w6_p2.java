package nptelassignments;

import java.util.Scanner;

public class w6_p2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // take input from user
        System.out.print("Enter the num1 value: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the num2 value: ");
        int num2 = sc.nextInt();

        // outer try and  catch block
        try{
             // inner try and catch block
             try{
                int result = num1/num2;
                System.out.println("Division successful: ");
                System.out.println("Result is: "+result);
             } catch(ArithmeticException e) {
                System.out.println("Cannot divide by zero");

             }
        } catch (Exception e){
            System.out.println("An Unexpected Error Ocur: ");
        }

        sc.close();
    }
}
