package nptelassignments;

import java.util.Scanner;

public class w12_p1 {

    // declare the class
    static class Student {
        String name;
        int roll;

        public Student(String name, int roll) {
            this.name = name;
            this.roll = roll;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the student name:");
        String name = sc.nextLine();
        System.out.print("Enter the student roll no: ");
        int roll = sc.nextInt();

        Student s = new Student(name, roll);

        System.out.println("Student Name:" + s.name);
        System.out.println("Student Roll Number:" + s.roll);

        sc.close();
    }
}
