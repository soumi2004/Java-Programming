package nptelassignments;

import java.util.Scanner;

class SquareThread extends Thread {
    private int begin;
    private int end;

    public SquareThread(int begin, int end) {
        this.begin = begin;
        this.end = end;
    }

    synchronized public void run() {
        if (begin > end) {
            for (int i = begin; i >= end; i--) {
                System.out.println(i * i);
            }
        } else {
            for (int i = begin; i <= end; i++) {
                System.out.println(i * i);
            }
        }
    }
}

public class w9_p3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the begin of square calculation: ");
        int begin = sc.nextInt();
        System.out.print("Enter the endmof square calculation: ");
        int end = sc.nextInt();
        sc.close();

        SquareThread t1 = new SquareThread(begin, end);
        SquareThread t2 = new SquareThread(end, begin);

        t1.start();
        t2.start();
    }
}
