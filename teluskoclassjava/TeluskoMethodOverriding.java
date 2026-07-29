package teluskoclassjava;

class Parent {
    public void show() {
        System.out.println("in A show");
    }

    public void config() {
        System.out.println("in A Config");
    }
}

class Child extends Parent {
    public void show1() {
        System.out.println("in B Show");
    }
}

public class TeluskoMethodOverriding {
    public static void main(String[] args) {
        Parent obj = new Parent();
        obj.show();
        obj.config();
    }
}