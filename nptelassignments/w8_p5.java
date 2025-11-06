package nptelassignments;

public class w8_p5 {

    static class Counter {
        int count = 0;

        // synchronized method
        public synchronized void increament() {
            count++;
        }
    }

    // thread class to run increament
    static class MyThread extends Thread {
        Counter c;

        MyThread(Counter c) {
            this.c = c;
        }

        @Override
        public void run() {
            for (int i = 1; i <= 1000; i++) {
                c.increament();
            }
        }

    }

    public static void main(String[] args) {

        Counter c = new Counter();

        // create two Threads
        MyThread t1 = new MyThread(c);
        MyThread t2 = new MyThread(c);

        // start the both Thread
        t1.start();
        t2.start();

        try {
            // wait for both thread to finish
            t1.join();
            t2.join();
        } catch (InterruptedException e) {

        }
        System.out.println("Final count is: " + c.count);
    }
}
