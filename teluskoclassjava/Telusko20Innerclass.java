package teluskoclassjava;

abstract class A {
    abstract public void show();

    abstract public void config();
}

public class Telusko20Innerclass {
    public static void main(String[] args) {

        A obj = new A() { // Anonymous inner class

            public void show() {
                System.out.println("in new show.");
            }

            public void config() {
                System.out.println("in config");
            }
        };

        obj.show();
    }
}