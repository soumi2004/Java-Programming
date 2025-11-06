package nptelassignments;

public class w8_p3 {
    static class MyThread extends Thread {

        public void run() {
            // print "Thread is running"
            System.out.println("Thread is running");
        }
    }

    public static void main(String[] args) {
        // Create a MyThread object
        MyThread t = new MyThread();
        System.out.println("Thread state before start");

        // Start the thread
        t.start();
        System.out.println("Thread state after start");

        // Wait for thread to finish using join()
        try {
            t.join();
        } catch (InterruptedException e) {

        }
        System.out.println("Thread state after completion");

    }
}
