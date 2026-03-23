package teluskoclassjava;

class Human {
    private int age;
    private String name;

    public Human() // default
    {
        age = 12;
        name = "Tina";
    }

    public Human(int age, String name) // Parameterized Constructor
    {
        this.age = age;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

public class Telusko15Encapsulation {
    public static void main(String[] args) {
        Human obj = new Human();
        Human obj1 = new Human();
        System.out.println(obj.getName() + " : " + obj.getAge());
        System.out.println(obj1.getName() + " : " + obj1.getAge());

        obj.setAge(15);
        obj.setName("Mina");

        // System.out.println(obj.getName() + " : " + obj.getAge());
    }
}
