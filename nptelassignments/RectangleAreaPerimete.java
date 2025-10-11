package nptelassignments;

import java.util.Scanner;

public class RectangleAreaPerimete {
    public static void main(String[] args) {
        
    
    Scanner sc = new Scanner(System.in);

    // taking input of length and width from user
    System.out.print("Enter the length of the rectangle:");
    int length = sc.nextInt();

    System.out.print("Enter the width of the rectangle:");
    int width = sc.nextInt();

    int area = length * width;
    int perimeter = 2 * (length + width);

   // Printing results
        System.out.println("Area of the rectangle = " + area);
        System.out.println("Perimeter of the rectangle = " + perimeter);

        sc.close();
    
}

}
