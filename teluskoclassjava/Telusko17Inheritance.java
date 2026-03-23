package teluskoclassjava;

class Calc {
    public int add(int n1, int n2) {
        int result = n1 + n2;
        return result;
    }

    public int sub(int n1, int n2) {
        int result = n1 - n2;
        return result;
    }
}

class AdvCalc extends Calc {
    public int multi(int n1, int n2) {

        int result = n1 * n2;
        return result;
    }

    public int div(int n1, int n2) {
        int result = n1 / n2;
        return result;
    }
}

class VeryAdvCalc extends AdvCalc {
    public double power(int n1, int n2) {
        return Math.pow(n1, n2);
    }
}

public class Telusko17Inheritance {
    public static void main(String[] args) {
        VeryAdvCalc obj = new VeryAdvCalc();
        int r1 = obj.add(4, 5);
        int r2 = obj.sub(7, 6);
        int r3 = obj.multi(7, 6);
        int r4 = obj.div(12, 6);
        double r5 = obj.power(4, 2);

        System.out.println(r1 + " " + r2 + " " + r3 + " " + r4 + " " + r5);
    }

}
