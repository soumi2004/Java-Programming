package myprogramms;

import java.util.Scanner;

class circle {

    double radius;

    circle(double radius) {
        this.radius = radius;
    }

}

public class Circle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // take radius input from user
        System.out.print("Enter the radius of the circle: ");
        double r = sc.nextDouble();

        circle c1 = new circle(r);
        System.out.println("The radius of the circle is:" + c1.radius);

        sc.close();
    }

}
