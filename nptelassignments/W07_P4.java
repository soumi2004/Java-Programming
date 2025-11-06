package nptelassignments;

import java.util.Scanner;

// Class implementing Runnable for printing numbers
class PrintNumbers implements Runnable {
    private int start;
    private int end;

    // Constructor to initialize start and end range
    public PrintNumbers(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        // Print numbers from start to end, skipping by 2 each time
        for (int i = start; i <= end; i += 2) {
            System.out.println(Thread.currentThread().getName() + ": " + i);
        }
    }
}

// Main class
public class W07_P4 {
    // Code to create two threads, one printing even numbers and the other printing
    // odd numbers
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the starting and ending range for even numbers:");
        int evenStart = scanner.nextInt();
        int evenEnd = scanner.nextInt();

        System.out.print("Enter the starting and ending range for odd numbers:");
        int oddStart = scanner.nextInt();
        int oddEnd = scanner.nextInt();

        // Create threads for even and odd numbers
        Thread evenThread = new Thread(new PrintNumbers(evenStart, evenEnd), "EvenThread");
        Thread oddThread = new Thread(new PrintNumbers(oddStart, oddEnd), "OddThread");

        try {
            // Start even thread first
            System.out.println("\nStarting EvenThread...");
            evenThread.start();

            // Wait for even thread to complete before starting odd thread
            evenThread.join();

            System.out.println("\nStarting OddThread...");
            oddThread.start();

            // Wait for odd thread to complete
            oddThread.join();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        scanner.close();
        System.out.println("\nBoth threads have finished execution.");
    }
}
