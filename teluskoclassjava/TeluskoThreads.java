package teluskoclassjava;

class Z {

}

// class P extends Thread {
// public void run() {
// for (int i = 1; i <= 100; i++) {
// System.out.println("hi");

// try {
// Thread.sleep(10);
// } catch (InterruptedException e) {
// e.printStackTrace();
// }

// }
// }
// }

// class Q extends Thread {
// public void run() {
// for (int i = 1; i <= 100; i++) {
// System.out.println("hello");

// try {
// Thread.sleep(10);
// } catch (InterruptedException e) {
// e.printStackTrace();
// }
// }
// }

// }

// class P implements Runnable {
// public void run() {
// for (int i = 1; i <= 5; i++) {
// System.out.println("hi");

// try {
// Thread.sleep(15);
// } catch (InterruptedException e) {
// e.printStackTrace();
// }

// }
// }
// }

// class Q implements Runnable {
// public void run() {
// for (int i = 1; i <= 5; i++) {
// System.out.println("hello");

// try {
// Thread.sleep(15);
// } catch (InterruptedException e) {
// e.printStackTrace();
// }
// }
// }

// }

class Counter {
    int count;

    public synchronized void increment() {
        count++;
    }
}

public class TeluskoThreads {
    public static void main(String[] args) throws InterruptedException {

        Counter c = new Counter();
        Runnable obj1 = () -> {

            for (int i = 1; i <= 10000; i++) {

                c.increment();
                // System.out.println("hi");

                // try {
                // Thread.sleep(15);
                // } catch (InterruptedException e) {
                // e.printStackTrace();
                // }

            }
        };

        Runnable obj2 = () -> {

            for (int i = 1; i <= 10000; i++) {

                c.increment();

                // System.out.println("hello");

                // try {
                // Thread.sleep(15);
                // } catch (InterruptedException e) {
                // e.printStackTrace();
                // }

            }

        };

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(c.count);

        // obj1.start();
        // try {
        // Thread.sleep(5);
        // } catch (InterruptedException e) {
        // e.printStackTrace();
        // }
        // obj2.start();

    }

}
