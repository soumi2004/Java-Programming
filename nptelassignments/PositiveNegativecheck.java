package nptelassignments;

import java.util.Scanner;

public class PositiveNegativecheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // taking input from the user
        System.out.println("enter an integer");
        int number = sc.nextInt();

        // checking positive or negative
        if (number>=0){
            System.out.println(number + " is positive.");
        }
        else {
            System.out.println(number + " is negative");
        }

        sc.close();
    }
    

}
