package nptelassignments;

public class w8_p2 {
    // Create a class called MyRunnable that implements Runnable
    static class MyRunnable implements Runnable {

        public void run() {
            // print "Runnable thread is running"
            System.out.println("Runnable thread is running");
        }
    }

    public static void main(String[] args) {

        // create a Thread object using MyRunnable and start the thread
        MyRunnable r = new MyRunnable();
        Thread t = new Thread(r);
        t.start();
    }

}
