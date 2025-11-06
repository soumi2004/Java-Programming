package nptelassignments;

public class w8_p4 {
    // Create a class MyThread that extends Thread
    static class MyThread extends Thread {

        public void run() {
            // No output here to keep portal testing consistent
        }
    }

    public static void main(String[] args) {
        MyThread t = new MyThread();

        // set thread priority
        t.setPriority(8);

        // start thread
        t.start();

        // print priority
        System.out.print("Thread priority is: " + t.getPriority());
    }
}
