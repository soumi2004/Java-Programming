package teluskoclassjava;

import java.io.BufferedReader;
import java.io.InputStreamReader;

// import java.io.BufferedReader;
// import java.io.IOException;
// // import java.io.InputStreamReader;
// import java.util.Scanner;

// public class TeluskoIO {

//     public static void main(String[] args) throws IOException {
//         System.out.println("Enter a number");

//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         System.out.println(num);

//         sc.close();

//         // InputStreamReader in = new InputStreamReader(System.in);
//         // BufferedReader bf = new BufferedReader(in);

//         // int num = Integer.parseInt(bf.readLine());
//         // System.out.println(num);

//         // bf.close();

//     }
// }

import java.io.*;

public class TeluskoIO {

    public static void main(String[] args) throws IOException {

        int num = 0;

        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {

            num = Integer.parseInt(br.readLine());
            System.out.println(num);
        }
    }
}