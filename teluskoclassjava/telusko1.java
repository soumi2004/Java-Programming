package teluskoclassjava;

import java.util.Scanner;

public class telusko1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the vlue of x: ");
        int x = sc.nextInt();
        System.out.print("Enter the value of y: ");
        int y = sc.nextInt();
        System.out.print("Enter the value of z");
        int z = sc.nextInt();

        if (x > y && x > z) {
            System.out.println(x);
            System.out.println("Thank you");
        } else if (y > z) {
            System.out.println(y);

        } else {
            System.out.println(z);
        }

        sc.close();
    }
}
