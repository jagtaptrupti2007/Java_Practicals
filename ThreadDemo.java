class MyRunnable implements Runnable {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Runnable Thread: " + i);
            try {
                Thread.sleep(500);
            }
            catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}
// Creating thread by extending Thread class
class MyThread extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread Class: " + i);
            try {
                Thread.sleep(500);
            }
            catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}
// Main class
public class ThreadDemo {
    public static void main(String[] args) {
        // Creating thread using Runnable interface
        MyRunnable obj = new MyRunnable();
        Thread t1 = new Thread(obj);
        // Creating thread using Thread class
        MyThread t2 = new MyThread();
        // Setting thread names
        t1.setName("Runnable-Thread");
        t2.setName("My-Thread");
        // Setting thread priorities
        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.MAX_PRIORITY);
        System.out.println("Thread 1 Name: " + t1.getName());
        System.out.println("Thread 2 Name: " + t2.getName());
        System.out.println("Thread 1 Priority: " + t1.getPriority());
        System.out.println("Thread 2 Priority: " + t2.getPriority());
        // Starting threads
        t1.start();
        t2.start();
        try {
            // Main thread waits for t1 and t2
            t1.join();
            t2.join();
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }
        System.out.println("Main Thread Completed!");
    }
}
