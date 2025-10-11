package myprogramms;

import java.util.Scanner;

public class circlecalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // take input from user
        System.out.println("Enter the radius of the circle: ");
        int radius = sc.nextInt();

        // calculations
        double circumference = 2 * Math.PI * radius;
        double area = Math.PI * radius * radius;

        // output
        System.out.println("Radius: "+radius);
        System.out.println("Circumference: "+circumference);
        System.out.println("area: "+area);
        
        sc.close();
    }
    
}
