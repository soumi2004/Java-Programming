package teluskoclassjava;

// Static Variable
// class Mobile {
//     String brand;
//     int price;
//     String network;
//     static String name;

//     public void show() {
//         System.out.println(brand + " " + price + " " + name + " ");
//     }
// }

// public class Telusko14Static {
//     public static void main(String[] args) {
//         Mobile obj1 = new Mobile();
//         obj1.brand = "Apple";
//         obj1.price = 150000;
//         Mobile.name = "Smartphone";

//         Mobile obj2 = new Mobile();
//         obj2.brand = "Samsung";
//         obj2.price = 17000;
//          Mobile.name = "Smartphone";

//         obj1.show();
//         obj2.show();
//     }
// }
// Static Block -

// class Mobile {
//     String brand;
//     int price;
//     static String name;

//     public Mobile() {
//         brand = "";
//         price = 200;
//         System.out.println("in constructor");
//     }

//     static {
//         name = "phone";
//         System.out.println("in static block");
//     }

//     public void show() {
//         System.out.println(brand + ":" + price + ":" + name + ":");
//     }
// }

// public class Telusko14Static {
//     public static void main(String[] args) throws ClassNotFoundException {

//         Class.forName("teluskoclassjava.Mobile");
//         Mobile obj1 = new Mobile();
//         obj1.brand = "Apple";
//         obj1.price = 150000;
//         Mobile.name = "Smartphone";

//     }
// }

// Static Method -

class Mobile {
    String brand;
    int price;
    static String name;

    public void show() {
        System.out.println(brand + ":" + price + ":" + name + ":");
    }

    public static void show1(Mobile obj) {
        System.out.println(obj.brand + ":" + obj.price + ":" + name + ":");
    }
}

public class Telusko14Static {
    public static void main(String[] args) {

        Mobile obj1 = new Mobile();
        obj1.brand = "Apple";
        obj1.price = 150000;
        Mobile.name = "Smartphone";

        Mobile obj2 = new Mobile();
        obj2.brand = "Samsung";
        obj2.price = 15000;
        Mobile.name = "Smartphone";

        obj1.show();
        obj2.show();

        Mobile.show1(obj1);

    }
}