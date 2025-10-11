package nptelassignments;

import java.util.Scanner;

public class w5_p5 {

    @SuppressWarnings("null")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the integer value: ");
        int i = sc.nextInt();   // user input

        try {
            switch (i) {
                case 0:
                    int zero = 0;
                    System.out.println(92 / zero);  // ArithmeticException
                    break;

                case 1:
                    int[] b = null;
                    System.out.println(b[0]);  // NullPointerException
                    break;

                default:
                    System.out.println("No exception");
            }
        }
        catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}
