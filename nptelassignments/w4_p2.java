package nptelassignments;

import java.util.Scanner;

public class w4_p2 {
     
    static class car {
        public int speed;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print
        ("Enter the speed value: ");
        int s= sc.nextInt();

        car c = new car();
        c.speed = s;
        System.out.print("Speed is: "+ c.speed);
        sc.close();
    }
}
