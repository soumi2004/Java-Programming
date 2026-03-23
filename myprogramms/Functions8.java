package myprogramms;

import java.util.Scanner;

public class Functions8 {
    public static double getCircumference(double radius) {
        double circumference = 2 * Math.PI * radius;
        return circumference;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the radius of the circle: ");
        double r = sc.nextDouble();

        double result = getCircumference(r);
        System.out.print("Circumference of circle: " + result);

        sc.close();
    }
}
