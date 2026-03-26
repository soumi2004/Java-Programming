// package myprogramms;

// //import java.io.InputStreamReader;
// import java.io.FileReader;
// import java.io.IOException;

// public class InputExample {

//     public static void main(String[] args) {

// try {
// InputStreamReader isr = new InputStreamReader(System.in);

// System.out.println("Enter some letters (press Enter to stop):");

// int letters;

// while ((letters = isr.read()) != '\n') {
// System.out.println((char) letters);
// }

// isr.close();

// } catch (IOException e) {
// System.out.println(e.getMessage());
// }

//     }
// }

package myprogramms;

import java.io.FileReader;
import java.io.IOException;

public class InputExample {

    public static void main(String[] args) {

        try (FileReader fr = new FileReader(
                "C:\\Users\\soumi\\OneDrive\\Desktop\\all works\\java program\\note.txt")) {

            int letters;

            while ((letters = fr.read()) != -1) {
                System.out.print((char) letters);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}