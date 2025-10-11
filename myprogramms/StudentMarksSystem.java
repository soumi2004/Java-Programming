package myprogramms;

import java.util.Scanner;

// Base class
class Student {
    String name;
    int commonMarks;

    Student() {}

    int calculateTotalMarks() {
        return commonMarks;
    }

    void printReport() {
        System.out.println("Name: " + name);
        System.out.println("Common Marks: " + commonMarks);
        System.out.println("Total Marks: " + calculateTotalMarks());
    }
}

// Science student
class ScienceStudent extends Student {
    int physics, chemistry, math;

    void getData(Scanner sc) {
        System.out.print("Enter name: ");
        name = sc.next();
        System.out.print("Enter common marks: ");
        commonMarks = sc.nextInt();
    }

    void getData1(Scanner sc) {
        System.out.print("Enter Physics marks: ");
        physics = sc.nextInt();
        System.out.print("Enter Chemistry marks: ");
        chemistry = sc.nextInt();
        System.out.print("Enter Math marks: ");
        math = sc.nextInt();
    }

    void disp() {
        printReport();
    }

    @Override
    int calculateTotalMarks() {
        return commonMarks + physics + chemistry + math;
    }
}

// Commerce student
class CommerceStudent extends Student {
    int accounts, economics, businessStudies;

    void getData(Scanner sc) {
        System.out.print("Enter name: ");
        name = sc.next();
        System.out.print("Enter common marks: ");
        commonMarks = sc.nextInt();
    }

    void getData2(Scanner sc) {
        System.out.print("Enter Accounts marks: ");
        accounts = sc.nextInt();
        System.out.print("Enter Economics marks: ");
        economics = sc.nextInt();
        System.out.print("Enter Business Studies marks: ");
        businessStudies = sc.nextInt();
    }

    void disp() {
        printReport();
    }

    @Override
    int calculateTotalMarks() {
        return commonMarks + accounts + economics + businessStudies;
    }
}

// Arts student
class ArtsStudent extends Student {
    int history, geography, literature;

    void getData(Scanner sc) {
        System.out.print("Enter name: ");
        name = sc.next();
        System.out.print("Enter common marks: ");
        commonMarks = sc.nextInt();
    }

    void getData3(Scanner sc) {
        System.out.print("Enter History marks: ");
        history = sc.nextInt();
        System.out.print("Enter Geography marks: ");
        geography = sc.nextInt();
        System.out.print("Enter Literature marks: ");
        literature = sc.nextInt();
    }

    void disp() {
        printReport();
    }

    @Override
    int calculateTotalMarks() {
        return commonMarks + history + geography + literature;
    }
}

// Main class
public class StudentMarksSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // ✅ only one scanner

        System.out.println("Enter your Stream (science / commerce / arts):");
        String stream = sc.next().toLowerCase();

        if (stream.equals("science")) {
            ScienceStudent obj1 = new ScienceStudent();
            obj1.getData(sc);
            obj1.getData1(sc);
            obj1.disp();
        } else if (stream.equals("commerce")) {
            CommerceStudent obj1 = new CommerceStudent();
            obj1.getData(sc);
            obj1.getData2(sc);
            obj1.disp();
        } else if (stream.equals("arts")) {
            ArtsStudent obj1 = new ArtsStudent();
            obj1.getData(sc);
            obj1.getData3(sc);
            obj1.disp();
        } else {
            System.out.println("Invalid stream entered!");
        }

        sc.close(); // ✅ closes scanner safely at the very end
    }
}