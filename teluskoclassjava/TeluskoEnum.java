package teluskoclassjava;

// enum Status {
//    Running, Failed, Pending, Success;
// }

enum Laptop {

    Macbook(2000),
    XPS(2200),
    Surface(1500),
    ThinkPad(1600);

    private int price;

    // Constructor
    private Laptop(int price) {
        this.price = price;
    }

    // Getter method
    public int getPrice() {
        return price;
    }

    // Setter method
    public void setPrice(int price) {
        this.price = price;
    }

}

public class TeluskoEnum {
    public static void main(String[] args) {
        // Status s = Status.Success;
        // System.out.println(s.getClass().getSuperclass());

        // switch (s) {
        // case Running:
        // System.out.println("ALL GOOD..");
        // break;

        // case Failed:
        // System.out.println("TRY AGAIN..");
        // break;

        // case Pending:
        // System.out.println("PLEASE WAIT..");
        // break;

        // default:
        // System.out.println("DONE..");
        // break;
        // }

        Laptop lap = Laptop.Macbook;
        System.out.println(lap + " : " + lap.getPrice());

    }
}
