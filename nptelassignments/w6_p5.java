//Create a method called calculateSquareRoot

//The method reads a number and returns its square root

//If the number is negative, it throws an Exception

//In the main method, use a try-catch block to handle the error

package nptelassignments;

import java.util.Scanner;

public class w6_p5 {
    // Method to calculate square root, may throw Exception
    public static double calculateSquareRoot(double num) throws Exception {
if (num < 0) {
    throw new Exception("Negative number"); // Throw exception if input is invalid
}
return Math.sqrt(num); // Return square root for valid input
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // take input from user
        System.out.print("Enter the value of number: ");
        int number = sc.nextInt();

        try{
            double result = calculateSquareRoot(number);
            System.out.println("Square root is: "+result);
            
        } catch(Exception e) {
            System.out.println("Cannot calculate square root of negative number. ");
        } finally {
            System.out.println("Programe End. ");
        }

        sc.close();
    }

    
}
