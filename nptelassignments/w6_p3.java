package nptelassignments;

import java.util.Scanner;

public class w6_p3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // take input from user
        System.out.print("Enter the input from user for num1: ");
        int num1=sc.nextInt();
        System.out.print("Enter the input from user for num2: ");
        int num2 = sc.nextInt();

        try{
            int result = num1/num2;
            System.out.println("Division Successful. ");
            System.out.println("Result is: "+result);
        } catch(ArithmeticException e){
            System.out.println("Cannot be Devided by Zero: ");
        } catch(Exception e){
            System.out.println("Another unexpected error ocured: ");
        }

        sc.close();
    }
}
