package nptelassignments;

import java.util.Scanner;

public class w12_p3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // take the input from user
        System.out.print("Enter the number value: ");
        int num = sc.nextInt();

        if (num > 0) {
            System.out.println("Positive Number:");
        } else {
            if (num < 0) {
                System.out.println("Negative Number");
            } else {
                System.out.println("Zero");
            }
        }

        sc.close();

    }
}
