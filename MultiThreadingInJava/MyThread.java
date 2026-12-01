public class MyThread extends Thread{
    /*
     * ================================================================
     * THREAD STATES KNOWN TO THE JAVA VIRTUAL MACHINE (JVM)
     * ================================================================
     *
     * java.lang.Thread.State is the thread state information that Java
     * exposes through Thread.getState(). The JVM may use several internal
     * implementation states, but application code can observe only these
     * six public Thread.State values:
     *
     * 1. NEW
     *    - The Thread object has been created, but start() has not run.
     *    - No OS thread has necessarily been created for it yet.
     *
     * 2. RUNNABLE
     *    - start() has been called and the thread is eligible to execute.
     *    - Its Java code may actually be running, or it may be waiting for
     *      an OS CPU scheduler time slice. This single JVM state therefore
     *      combines two OS-level situations:
     *        - running on a processor
     *        - ready/runnable in a queue
     *
     * 3. BLOCKED
     *    - The thread is trying to enter a synchronized method or block,
     *      but an object monitor is currently held by another thread.
     *
     * 4. WAITING
     *    - The thread is waiting indefinitely. It normally waits until
     *      another thread calls notify(), notifyAll(), or unpark(), or until
     *      a wait-related operation such as join() completes.
     *    - Examples: Object.wait(), LockSupport.park(), and Thread.join().
     *
     * 5. TIMED_WAITING
     *    - The thread is waiting for a limited amount of time.
     *    - Examples: Thread.sleep(time), Object.wait(time),
     *      Thread.join(time), and timed lock/wait operations.
     *
     * 6. TERMINATED
     *    - The thread's run() method has completed normally or via an
     *      uncaught exception. It cannot be started again.
     *
     * ================================================================
     * THREAD STATES KNOWN TO THE OPERATING SYSTEM (OS)
     * ================================================================
     *
     * The OS has its own native/scheduler/threading states. Their names and
     * reporting tools vary by OS (Windows, Linux, macOS, etc.). They can
     * include ready, running, waiting/sleeping, blocked, stopped, and
     * stopped-while-processing a signal or interrupt.
     *
     * Important Java/OS relationship:
     * - Java's RUNNABLE may map to an OS "ready" or "running" state.
     * - Java's WAITING/TIMED_WAITING/BLOCKED may correspond to OS waiting
     *   or blocked queue states, but Java's getState() intentionally does
     *   not expose the OS's exact internal state.
     * - One Java thread usually represents a native thread on the host OS,
     *   although virtual-thread implementations and JVM internals differ.
     * - OS states are hidden by java.lang.Thread.State and are only visible
     *   through OS tools such as Task Manager, jstack plus OS information,
     *   Linux ps/top/proc, or platform debugging/profiling tools.
     *
     * A mapping is not exact: Java reports synchronization and wait concepts,
     * while the OS reports CPU and kernel scheduling concepts.
     */
    @Override
    public void run(){
        System.out.print(Thread.currentThread().getName());
        System.out.println(" is Running");
        try{
            Thread.sleep(2000);
        }
        catch(InterruptedException e){
            System.err.println(e);
        }
    }

    // Prints a thread's name and the JVM-visible state.
    private static void printState(String label, Thread thread){
        System.out.println(label + " [" + thread.getName() + "]: " + thread.getState());
    }

    public static void main(String[] args) throws InterruptedException{
         MyThread thread = new MyThread();//New State
         System.out.println("Thread-0 Initial State : " + thread.getState());
         thread.start();//Runnable State.
         System.out.println("Thread-0 State After Start method is called! : " + thread.getState());
         Thread.sleep(100);// static method of thread class pause the main thread execution state till 100ms
         System.out.println("Main Thread State : " + Thread.currentThread().getState());// Main Thread State
         System.out.println("Thread-0 State " + thread.getState());
         thread.join();//main method will wait for thread to get terminated(finished)
         System.out.println(thread.getState());

         // Demonstrate BLOCKED: a monitor holder makes another thread wait
         // before it can enter a synchronized block.
         final Object monitor = new Object();
         Thread monitorHolder = new Thread(() -> {
             synchronized(monitor){
                 try{
                     Thread.sleep(700);
                 }
                 catch(InterruptedException e){
                     System.err.println(e);
                 }
             }
         }, "Monitor-Holder");

         Thread blockedThread = new Thread(() -> {
             synchronized(monitor){
                 System.out.println("Blocked demonstration finished.");
             }
         }, "Blocked-Thread");

         monitorHolder.start();
         Thread.sleep(50);
         blockedThread.start();
         Thread.sleep(50);
         printState("BLOCKED demonstration", blockedThread);
         blockedThread.join();
         monitorHolder.join();

         // Demonstrate WAITING: wait() releases the monitor and waits
         // indefinitely until notify() or notifyAll() is called.
         final Object waitMonitor = new Object();
         Thread waitingThread = new Thread(() -> {
             synchronized(waitMonitor){
                 try{
                     waitMonitor.wait();
                     System.out.println("Waiting demonstration was notified.");
                 }
                 catch(InterruptedException e){
                     System.err.println(e);
                 }
             }
         }, "Waiting-Thread");

         waitingThread.start();
         Thread.sleep(50);
         printState("WAITING demonstration", waitingThread);
         synchronized(waitMonitor){
             waitMonitor.notifyAll();
         }
         waitingThread.join();
         printState("Final state", waitingThread);
   }
}