class MyThread extends Thread {

    MyThread(String name) {
        super(name);
    }

    // Demonstration of run()
    public void run() {
        System.out.println(getName() + " is running");

        try {
            // Demonstration of sleep()
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Thread interrupted");
        }

        System.out.println(getName() + " has completed");
    }
}

public class ThreadMethodsDemo {

    public static void main(String[] args) {

        MyThread t1 = new MyThread("Student-Thread");

        // getName()
        System.out.println("Thread Name: " + t1.getName());

        // getPriority()
        t1.setPriority(7);
        System.out.println("Thread Priority: " + t1.getPriority());

        // isAlive() before start
        System.out.println("Before start: " + t1.isAlive());

        // start()
        t1.start();

        // isAlive() after start
        System.out.println("After start: " + t1.isAlive());

        try {
            // join()
            t1.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread interrupted");
        }

        // isAlive() after completion
        System.out.println("After completion: " + t1.isAlive());
    }
}
