/*
 * DEADLOCK EXAMPLE
 *
 * A deadlock is a situation in multithreading where two or more threads wait
 * forever because every thread needs a resource that another thread holds.
 *
 * This example uses two resources: a Pen object and a Paper object.
 * Task1/Thread-1 tries to acquire Pen first and then Paper.
 * Task2/Thread-2 tries to acquire Paper first and then Pen.
 *
 * A deadlock requires four conditions:
 * 1. Mutual exclusion: one thread at a time can own a resource.
 * 2. Hold and wait: a thread holds one resource while waiting for another.
 * 3. No preemption: resources are not forcibly removed from a thread.
 * 4. Circular wait: Thread-1 waits for a resource held by Thread-2, while
 *    Thread-2 waits for a resource held by Thread-1.
 *
 * Because synchronization uses each object's intrinsic monitor (lock), every
 * synchronized method implicitly locks "this" for the duration of the method.
 */


// Solution: if we change the order of acquiring lock(make it consistent order) of thread,then we can resolve Deadlock Situation.

// Represents the pen resource. The Pen object itself is used as a lock.
class Pen {
    /*
     * synchronized makes this method acquire the intrinsic lock of the current
     * Pen object (the object represented by "this") before method execution.
     * The lock remains held until this method exits.
     *
     * paper is the second resource Thread-1 tries to use.
     */

    // Method Declared with Synchronized keyword means method has acquired intrinsic lock of the object that the method belongs to
    // One Strategy to resolve Deadlock is to make sure that the thread should acquire locks in consistent order.
    public synchronized void writeWithPenAndPaper(Paper paper){
        // Print the name of the thread that currently owns the Pen lock.
        // Thread.currentThread() obtains this executing thread.
        // getName() obtains its configured name, such as "Thread-1".
        System.out.println(Thread.currentThread().getName()
                + " is using pen " + this
                + " and trying to use paper");

        /*
         * Calling paper.finishWriting() while this Pen lock is still held means
         * Thread-1 holds Pen and now attempts to enter Paper's synchronized method.
         * This method call blocks if Task2 already holds Paper's lock.
         */
        paper.finishWriting();
    }

    /*
     * Entering this synchronized method requires the Pen object's lock.
     * It prints the thread currently using the Pen and then releases the lock
     * automatically when the method finishes.
     */
    public synchronized void finishWriting(){
        System.out.println(Thread.currentThread().getName()
                + " finished using pen " + this);
    }
}


// Represents the paper resource. The Paper object itself is used as a lock.
class Paper {
    /*
     * synchronized makes this method acquire the intrinsic lock of the current
     * Paper object before execution.
     *
     * pen is the second resource Thread-2 tries to use.
     */
    public synchronized void writeWithPenAndPaper(Pen pen){
        // Print the name of the thread that currently owns the Paper lock.
        System.out.println(Thread.currentThread().getName()
                + " is using paper " + this
                + " and trying to use pen");

        /*
         * Calling pen.finishWriting() while this Paper lock is still held means
         * Thread-2 holds Paper and now attempts to enter Pen's synchronized method.
         * This method call blocks if Task1 already holds Pen's lock.
         */
        pen.finishWriting();
    }

    /*
     * Entering this synchronized method requires the Paper object's lock.
     * It prints the thread currently using the Paper and then releases the lock
     * automatically when the method finishes.
     */
    public synchronized void finishWriting(){
        System.out.println(Thread.currentThread().getName()
                + " finished using paper " + this);
    }
}


// Task1 implements Runnable, so one of the application's Thread objects can run it.
class Task1 implements Runnable {
    // private stores references that are only needed inside this task class.
    private Pen pen;
    private Paper paper;

    /*
     * Constructor receives the shared Pen and Paper objects.
     * Both threads receive references to the same objects, so they compete for
     * the same locks rather than separate locks.
     */
    public Task1(Pen pen, Paper paper){
        // "this.pen" refers to the instance field; "pen" refers to constructor input.
        this.pen = pen;
        // "this.paper" refers to the instance field; "paper" refers to constructor input.
        this.paper = paper;
    }


    // @Override confirms that run() implements the Runnable interface method.
    @Override
    public void run(){
        /*
         * Thread-1 starts on Pen and then tries to enter Paper.
         * Because writeWithPenAndPaper is synchronized, entering it locks this Pen.
         * That gives Thread-1 a "Pen held, waiting for Paper" state.
         */
        pen.writeWithPenAndPaper(paper);
    }
}


// Task2 is the second Runnable and deliberately uses the opposite lock order.
class Task2 implements Runnable {
    // Stores references to the same shared resources used by Task1.
    private Pen pen;
    private Paper paper;

    /*
     * Constructor initializes this task's Pen and Paper references.
     * The constructor name must match the class name; therefore, this is
     * Task2(Pen, Paper), not Task1(Pen, Paper).
     */
    public Task2(Pen pen, Paper paper){
        this.pen = pen;
        this.paper = paper;
    }


    // @Override confirms that this method supplies Task2's thread behavior.
    @Override
    public void run(){
        /*
         * Thread-2 starts on Paper and then tries to enter Pen.
         * Because writeWithPenAndPaper is synchronized, entering it locks this Paper.
         * That gives Thread-2 a "Paper held, waiting for Pen" state.
         */
        synchronized (pen){//it will make sure that thread2 will only hold paper lock if and only if it will get pen lock earlier
        paper.writeWithPenAndPaper(pen);
        }
    }
}


// Public class name matches the source file name: DeadlockExample.java.
public class DeadlockExample{
    /*
     * Main is static because the JVM calls it directly as the class entry point,
     * before it creates any instance of DeadlockExample.
     */
    public static void main(String[] args){
       // Create exactly one shared Paper object for both tasks.
       Paper paper = new Paper();
       // Create exactly one shared Pen object for both tasks.
       Pen pen = new Pen();

       // Wrap the resources in the two different task configurations.
       // Task1 will try Pen first and Paper second.
       Task1 t1 = new Task1(pen, paper);
       // Task2 will try Paper first and Pen second.
       Task2 t2 = new Task2(pen, paper);

       /*
        * Create a Thread around each Runnable.
        * The second argument gives the thread a readable name used in messages.
        */
       Thread thread1 = new Thread(t1, "Thread-1");
       Thread thread2 = new Thread(t2, "Thread-2");

       // Schedule Thread-1. Its run() method eventually calls Task1.run().
       thread1.start();
       // Schedule Thread-2. It will run concurrently with Thread-1.
       thread2.start();

       /*
        * Execution may end without a deadlock if one thread completely finishes
        * before the other acquires the first lock. To demonstrate the deadlock,
        * both threads must acquire their first locks and then wait for the second.
        *
        * When that happens, both threads remain blocked forever:
        * Thread-1 owns Pen and waits for Paper.
        * Thread-2 owns Paper and waits for Pen.
        * Neither thread can release its lock because neither synchronized method
        * can continue or return. The JVM process remains running until terminated.
        */
    }
}