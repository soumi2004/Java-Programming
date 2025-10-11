package nptelassignments;

import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // input from user
        System.out.println("Enter a integer");
        int num = sc.nextInt();

        int count = 0;
  
      while (num != 0) {
        // num = num/10
        num /= 10;
        ++count;
      }
  
      System.out.print(count);

        sc.close();
    }
    
}
