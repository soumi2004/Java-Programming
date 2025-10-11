package nptelassignments;

import java.util.Scanner;
import java.util.InputMismatchException;

public class w5_p4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of array: ");
        int length = sc.nextInt();
        //Create an array
        int[] name = new int[length];
        int sum=0;

        System.out.println("Enter  integer values:");

        try{
            for(int i=0; i<length; i++){
            name[i] = sc.nextInt();
            sum=sum+name[i];
        }
        System.err.print(sum);
    }
    catch(InputMismatchException e) {
     System.out.print("You entered bad data.");
    }
    sc.close();
}
}