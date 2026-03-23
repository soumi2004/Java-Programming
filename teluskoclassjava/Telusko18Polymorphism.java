package teluskoclassjava;

// Parent class
class Shape {

    // Runtime Polymorphism (will be overridden)
    public void draw() {
        System.out.println("Drawing a shape");
    }

    // Compile-time Polymorphism (Method Overloading)
    public int area(int side) {
        return side * side; // square
    }

    public int area(int length, int breadth) {
        return length * breadth; // rectangle
    }
}

// Child class
class Circle extends Shape {

    // Method Overriding (Runtime Polymorphism)
    @Override
    public void draw() {
        System.out.println("Drawing a circle");
    }
}

public class Telusko18Polymorphism {
    public static void main(String[] args) {

        // 🔹 Compile-time Polymorphism
        Shape s1 = new Shape();
        System.out.println("Square Area: " + s1.area(5));
        System.out.println("Rectangle Area: " + s1.area(4, 6));

        System.out.println();

        // 🔹 Runtime Polymorphism
        Shape s2 = new Circle(); // Upcasting
        s2.draw(); // Calls Circle's draw()

    }
}