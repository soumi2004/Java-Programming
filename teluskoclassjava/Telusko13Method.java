package teluskoclassjava;

// class Computer {
//     public void playMusic() {

//         System.out.println("Music Playing..");

//     }

//     public String getMeAPen(int cost) {
//         if (cost >= 10) {

//             return "pen";

//         } else {

//             return "Nothing";

//         }

//     }
// }

// public class Telusko13Method {
//     public static void main(String[] args) {

//         Computer obj = new Computer();
//         obj.playMusic();
//         String str = obj.getMeAPen(10);
//         System.out.println(str);

//     }
// }

// method - overloading
class Calculator {

    int num; // instance variable

    public int add(int n1, int n2, int n3) {
        int result = n1 + n2 + n3;
        return result;
    }

    public int add(int n1, int n2) {
        int result = n1 + n2;
        return result;
    }

    public double add(double n1, int n2) {
        System.out.println(num);
        return n1 + n2;
    }
}

public class Telusko13Method {

    public static void main(String[] args) {
        Calculator obj = new Calculator();
        int r1 = obj.add(3, 4);
        System.out.println(r1);
    }
}