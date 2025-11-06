package nptelassignments;

public class w8_p1 {

    // create a class that extends thread
    static class MyThread extends Thread {

        public void run() {

            // Print "Thread is running" inside run method
            System.out.println("Thread is running");
        }
    }

    public static void main(String[] args) {
        MyThread t = new MyThread();

        // start the thread
        t.start();
    }
}
