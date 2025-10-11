package nptelassignments;

import java.util.Scanner;

public class w4p1 {
    
    static class Student {
        int rollNo;

        Student(int r){
            rollNo = r;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         
        System.err.println("Enter the student roll no: ");
        int r = sc.nextInt();
        Student s = new Student(r);
        System.out.print("Roll Number is: "+ s.rollNo);
    sc.close();
    }
}
