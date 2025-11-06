package nptelassignments;

import java.util.Scanner;

public class w12_p4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // take the input from user
        System.err.print("Enter the value of n: ");

        int n = sc.nextInt();
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        System.out.println("Sum of n number is: " + sum);

        sc.close();

    }
}
