package nptelassignments;

import java.util.Scanner;

public class w9_p5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input for first point
        System.out.print("Enter the x-coordinate of the first point: ");
        double x1 = sc.nextDouble();
        System.out.print("Enter the y-coordinate of the first point: ");
        double y1 = sc.nextDouble();

        // Input for second point
        System.out.print("Enter the x-coordinate of the second point: ");
        double x2 = sc.nextDouble();
        System.out.print("Enter the y-coordinate of the second point: ");
        double y2 = sc.nextDouble();

        // Create Point objects
        Point p1 = new Point(x1, y1);
        Point p2 = new Point(x2, y2);

        // Calculate distance
        double distance = p1.distance(p2);

        // Display result
        System.out.println("The distance between the two points is: " + distance);

        sc.close(); // Close the scanner
    }
}

class Point {
    private double x;
    private double y;

    // Constructor to initialize point
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Method to calculate Euclidean distance
    public double distance(Point p2) {
        double dx = p2.x - this.x;
        double dy = p2.y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
