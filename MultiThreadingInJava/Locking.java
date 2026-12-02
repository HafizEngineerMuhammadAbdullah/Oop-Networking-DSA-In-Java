// Intrinsic Locking:-This are built-in into every object in Java.You don't see them.But they are there.
//When you use a synchronzed keyword,you are using these automatic locks.

// Explicit/Manual Locks:- These are more advanced locks you can control yourslf using the Lock class from java.util.concurrent.locks.
// You explicitly say when to lock and unlock,giving you more control over how and when people can write in the notebook.  
public class Locking {
    private final Object lock1 = new Object();
    private final Object lock2 = new Object();

    public void method1() {
        synchronized (lock1) {
            System.out.println(Thread.currentThread().getName() + " acquired lock1");
            try {
                Thread.sleep(1000); // Simulate some work
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            synchronized (lock2) {
                System.out.println(Thread.currentThread().getName() + " acquired lock2");
            }
        }
    }

    public void method2() {
        synchronized (lock2) {
            System.out.println(Thread.currentThread().getName() + " acquired lock2");
            try {
                Thread.sleep(1000); // Simulate some work
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            synchronized (lock1) {
                System.out.println(Thread.currentThread().getName() + " acquired lock1");
            }
        }
    }



public static void  main(String[] args) throws InterruptedException{
        Locking locking = new Locking();
        Thread thread1 = new Thread(() -> locking.method1(), "Thread-1");
        Thread thread2 = new Thread(() -> locking.method2(), "Thread-2");

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();
    }
}