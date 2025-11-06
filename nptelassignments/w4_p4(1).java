package nptelassignments;

import java.util.Scanner;

public class w4_p4 {
    
    //  Declare a parent  class called Employee with a protected variable salary
    static class Employee {
     protected int salary;

    }
    // subclass Manager that inherits from Employee
    static class Manager extends Employee {

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // to enter the sallery value
        System.out.print("enter the salary amounnt: ");
        int s = sc.nextInt();

        // create a manager object
        Manager m = new Manager();
        m.salary = s;
        System.out.println("Salary is: " + m.salary );

        sc.close();
    }
}
