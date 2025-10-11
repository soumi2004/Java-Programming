package nptelassignments;

import java.util.Scanner;

interface Number {
    int findSqr(int i);// Returns the square of n
}

class A implements Number {
    int i , result ;
    public int findSqr(int i){
        result = i*i;
        return result;
    }
}

public class w5_p1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

         System.err.print("Enter the value of i: ");
        int i = sc.nextInt();
        
        A obj = new A();
         int result = obj.findSqr(i);
        System.err.println("Square = "+ result);

        sc.close();
    }
    

}
