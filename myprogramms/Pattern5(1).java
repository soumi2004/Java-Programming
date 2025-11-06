package myprogramms;

import java.util.Scanner;

public class Pattern5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter height n: ");
        int n =sc.nextInt();

        // outer loop
        for(int i =1;i<=n;i++){
            for(int j=1; j<=n-i;j++){
             System.out.print(" ");
            }
            // inner loop -> star print
            for(int j=1; j<=i;j++){
                System.out.print("*");
            }
            System.out.println();

        }

        sc.close();
    }
    
}
