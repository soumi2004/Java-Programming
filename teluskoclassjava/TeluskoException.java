
package teluskoclassjava;

// class SoumiliException extends Exception {
//     public SoumiliException(String string) {
//         super(string);
//     }
// }

// public class TeluskoException {

//     public static void main(String[] args) {

//         try {
//             Class.forName("teluskoclassjava.TeluskoException");
//         } catch (ClassNotFoundException e) {
//             System.out.println("not able to find the class" + e);
//         }

//         int i = 20;
//         int j = 0;

//         try {
//             j = 18 / i;

//             if (j == 0) {
//                 throw new SoumiliException("I dont want to print zero");
//             }

//         } catch (SoumiliException e) {
//             j = 18 / 1;
//             System.out.println(e.getMessage());
//         } catch (Exception e) {
//             System.out.println("Something went wrong.." + e);
//         }

//         System.out.println(j);
//         System.out.println("bye");
//     }
//}
class m {
    public void show() throws ClassNotFoundException {
        Class.forName("teluskoclassjava.TeluskoException");
    }
}

public class TeluskoException {

    static {
        System.out.println("Class Loaded");
    }

    public static void main(String[] args) {
        m obj = new m();
        try {
            obj.show();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}