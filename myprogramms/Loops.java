package myprogramms;

import java.util.Scanner;

public class Loops {
    
    public static void main(String[] args) {
        
         //for(int i = 0; i<11; i++){
        //    System.out.println(i);
        //}
       
        // int i = 0;
       // while ((i<11)) {
       //    System.out.println(i);
      //     i = i+1 ;//i++
       // }

      //int i=0;
       //do{
        //System.out.println(i);
       // i = i+1;
      // } while(i <11);

    //  int i=12;
    //  while (i<11) {
     //   System.out.println("Soumili");
     // }
//
      //do{
      //  System.out.println("Soumili");
      //} 
    //  while(i<11);
    Scanner sc = new Scanner(System.in);
    int n= sc.nextInt();

    int sum = 0;
    for(int i=0; i<=n; i++){
        sum=sum+i;
    }
     
    System.out.println(sum);

    sc.close();
    
    }
}
