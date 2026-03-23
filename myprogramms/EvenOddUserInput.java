package myprogramms;

import java.util.Scanner;

// Class that implements Runnable
class PrintNumbers implements Runnable {
    int start, end;
    boolean isEven;

    // Constructor
    PrintNumbers(int start, int end, boolean isEven) {
        this.start = start;
        this.end = end;
        this.isEven = isEven;
    }

    // run() method — code that runs in the thread
    public void run() {
        if (isEven) {
            System.out.println("Even numbers:");
            for (int i = start; i <= end; i++) {
                if (i % 2 == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Odd numbers:");
            for (int i = start; i <= end; i++) {
                if (i % 2 != 0) {
                    System.out.println(i);
                }
            }
        }
    }
}

// Main class
public class EvenOddUserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start number: ");
        int start = sc.nextInt();

        System.out.print("Enter end number: ");
        int end = sc.nextInt();

        // Create two threads
        Thread evenThread = new Thread(new PrintNumbers(start, end, true));
        Thread oddThread = new Thread(new PrintNumbers(start, end, false));

        // Start both threads
        evenThread.start();
        oddThread.start();

        sc.close();
    }
}
