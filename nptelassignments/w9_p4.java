package nptelassignments;

import java.util.Scanner;

public class w9_p4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter the input: ");
            int num = sc.nextInt();
            int result = num * num;
            System.out.print("The result is: " + result);
        } catch (Exception e) {
            System.out.println("Please enter the valid data! ");
        }
        sc.close();
    }
}
