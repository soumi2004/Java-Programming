package teluskoclassjava;

class Launch {
    public void abc() {
        A obj = new A();
        System.out.println(obj.marks);
    }
}

class A {
    protected int marks = 50;

    public void show() {

    }
}

class B {
    int marks;
}

class C extends A {
    public void abc() {
        System.out.println(marks);
    }
}

public class TeluskoDemo {
    public static void main(String[] args) {
        A obj = new A();
        System.out.println(obj.marks);
        obj.show();

        B obj1 = new B();
        System.out.println(obj1.marks);
    }
}
