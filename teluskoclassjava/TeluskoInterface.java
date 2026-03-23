package teluskoclassjava;

// Abstract parent class
// interface Computer {

//     void code();
// }

// // Laptop implementation
// class Laptop implements Computer {

//     @Override
//     public void code() {
//         System.out.println("Coding, compiling, running...");
//     }
// }

// // Desktop implementation
// class Desktop implements Computer {

//     @Override
//     public void code() {
//         System.out.println("Coding, compiling, running faster...");
//     }
// }

// // Developer class
// class Developer {

//     public void devApp(Computer computer) {
//         computer.code();
//     }
// }

// public class TeluskoInterface {

//     public static void main(String[] args) {

//         Developer navin = new Developer();

//         Computer laptop = new Laptop();
//         Computer desktop = new Desktop();

//         navin.devApp(laptop);
//         navin.devApp(desktop);
//     }
// }
interface G {
    int age = 44;
    String area = "Mumbai";

    void show();

    void config();
}

interface X {

    void run();

}

interface Y extends X {

}

class H implements G, X {
    public void show() {
        System.out.println("in show");
    }

    public void config() {
        System.out.println("in config");
    }

    public void run() {
        System.out.println("running..");
    }
}

public class TeluskoInterface {

    public static void main(String[] args) {
        G obj;
        obj = new H();
        obj.show();
        obj.config();

        X obj1 = new H();
        obj1.run();

        System.out.println(G.area);

    }

}