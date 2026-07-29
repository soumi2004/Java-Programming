package teluskoclassjava;

class Launch {
    public void abc() {
        DemoAb obj = new DemoAb();
        System.out.println(obj.Marks);
    }
}

class DemoAb {
    protected int Marks = 50;

    public void show() {

    }
}

class DemoBc {
    int marks;
}

class C extends DemoAb {
    public void abc() {
        System.out.println(Marks);
    }
}

public class TeluskoDemo {
    public static void main(String[] args) {
        DemoAb obj = new DemoAb();
        System.out.println(obj.Marks);
        obj.show();

        DemoBc obj1 = new DemoBc();
        System.out.println(obj1.marks);
    }
}
