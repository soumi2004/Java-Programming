package myprogramms;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileHandelling {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        File f = new File("diary.txt");

        System.out.println(" 1. Create 2. Write 3. Read 4. Append 5. Delete ");
        System.out.println("Enter Choice..");
        int choice = sc.nextInt();

        switch (choice) {
            case 1: // create
                if (f.createNewFile()) {
                    System.out.println("File created");
                } else {
                    System.out.println("Already exists..");
                }
                break;

            case 2: // write
                FileWriter fw = new FileWriter(f);
                System.out.println("Enter text..");
                fw.write(sc.nextLine());
                fw.close();
                System.out.println("Written");
                break;

            case 3: // read
                FileReader fr = new FileReader(f);
                int ch;
                while ((ch = fr.read()) != -1) {
                    System.out.println((char) ch);
                }
                fr.close();
                break;

            case 4: // append
                FileWriter fa = new FileWriter(f, true);
                System.out.println("Enter text: ");
                fa.write("\n" + sc.nextLine());
                fa.close();
                System.out.println("Append");
                break;

            default:
                System.out.println("Invalid choice");
                break;
        }

        sc.close();

    }
}
