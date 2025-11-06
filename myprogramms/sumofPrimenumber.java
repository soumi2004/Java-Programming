package myprogramms;

import java.util.Scanner;

public class sumofPrimenumber {

    public static int primeSum(int x, int y) {
        int sum = 0; // Variable to store sum of primes

        for (int i = x; i <= y; i++) {
            // Skip numbers less than 2 (1 and 0 are not prime)
            if (i < 2) 
                continue;

            boolean isPrime = true; // Assume the number is prime

            // Check if i is divisible by any number from 2 to i/2
            for (int j = 2; j <= i / 2; j++) {
                if (i % j == 0) { // If divisible, it's not prime
                    isPrime = false;
                    break; // Stop checking further
                }
            }

            // If number is prime, add it to the sum
            if (isPrime)
                sum += i;
        }

        return sum; // Return the total sum
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // take input from user
        System.out.print("Enter the value of x: ");
        int x= sc.nextInt();

        System.out.print("Enter the value of y: ");
        int y= sc.nextInt();

        int result = primeSum(x,y);
        System.out.println("Sum of prime numbers between " + x + " and " + y + " is: " + result);




        sc.close();

    }
    
}
