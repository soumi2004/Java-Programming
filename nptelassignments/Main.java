package nptelassignments;

import java.util.Scanner;

class cls1{
    public int add(int a,int b){
        System.out.println(a+b);
        return a+b;
    }
}

class cls2 extends cls1{
    void product(int a,int b){
        int product = a*b;
        System.out.println("product = "+ product);
    }
    void sumofSquare(int a,int b){
        int sumofSquare = (a*a)+(b*b);
        System.out.println("Sum of Square " + sumofSquare);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        cls2 obj=new cls2();
        int a=sc.nextInt();
        int b=sc.nextInt();

        obj.add(a,b);
        obj.product(a,b);
        obj.sumofSquare(a,b);

        sc.close();
    }
    
}
