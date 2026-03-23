package teluskoclassjava;

import java.util.Scanner;

class Calc { // class

    public int add(int n1, int n2) // method
    {
        int r = n1 + n2;
        return r;
    }
}

public class TeluskoObjectandClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER TWO NUMBER: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        Calc calc = new Calc(); // object

        int result = calc.add(num1, num2); // method call

        System.out.println(result);

        // int add = num1 + num2;

        // System.out.println("ADDITION OF TWO NUMBERS:" + add);

        sc.close();
    }
}
