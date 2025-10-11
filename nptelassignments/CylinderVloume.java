package nptelassignments;

import java.util.Scanner;

public class CylinderVloume {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // taking input from user
        System.out.println("Enter radius of cylinder:");
        int radius = sc.nextInt();

        System.out.println("Enter the hieght of cylinder");
        int height = sc.nextInt();

        double volume = Math.PI * radius * radius * height;
         
        System.out.println("the volume of cylinder is:" + volume);

        sc.close();
    }
    
}
