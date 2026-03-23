package teluskoclassjava;

import java.util.Scanner;

public class Telusko5loop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of i: ");
        int i = sc.nextInt();

        do {
            System.out.println("HI " + i);
            i++;
        } while (i <= 4);
        sc.close();
    }
}
