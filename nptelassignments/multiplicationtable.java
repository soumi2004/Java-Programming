package nptelassignments;

import java.util.Scanner;

public class multiplicationtable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // taking input from user
       System.out.println("Enter a number: ");
       int num = sc.nextInt();

       //printing multiplication table up to 4
       System.out.println("Multiplication Table of up to 4: " + num  );
        for (int i = 1; i <= 4; i++) {
            int result = num * i;
            System.out.println(num + " x " + i + " = " + result);
        }

        sc.close(); // Close scanner

    }
}
