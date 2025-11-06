package myprogramms;

class Pen {
    String color;
    String type;

    public void write() {
        System.out.println("writing something");
    }

    public void printColor() {
        System.out.println(this.color);
    }
}

class Pupil {
    String name;
    int age;

    public void printInfo() {
        System.out.println(this.name);
        System.out.println(this.age);
    }

    Pupil() {
        System.out.println("constructor called");
    }
}

public class OOPS {
    public static void main(String[] args) {
        Pupil s1 = new Pupil();
        s1.name = "Soumili";
        s1.age = 22;

        s1.printInfo();
    }
}