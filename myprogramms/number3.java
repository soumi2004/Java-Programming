package myprogramms;

import java.util.Scanner;

public class number3 {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     System.out.print("Enter the hieght n: ");
     int n = sc.nextInt();
     System.out.print("Enter the number valure: ");
     int number = sc.nextInt();

     // outer loop
     for(int i=1;i<=n;i++){
        for(int j=1;j<=i;j++){
            System.out.print(number+" ");
            number++;//number=number+1

        }
        System.out.println();

     }
     sc.close();
    }
}
