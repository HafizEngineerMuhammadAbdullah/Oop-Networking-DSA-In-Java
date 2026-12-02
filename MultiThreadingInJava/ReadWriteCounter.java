/*
 * This program demonstrates a ReentrantReadWriteLock.
 *
 * A normal synchronization lock would let only one thread use count at a time,
 * even when that thread only needs to read the value. A read/write lock separates
 * reading and writing:
 *
 * 1. Many reader threads may read at the same time.
 * 2. Only one writer thread may write at a time.
 * 3. A writer has exclusive access: no reader or other writer may use the counter
 *    while the writer lock is held.
 *
 * The result is that read operations can overlap, while count++ remains atomic
 * and protected from simultaneous updates.
 */

// Imports ReentrantReadWriteLock, the concrete lock implementation used here.
import java.util.concurrent.locks.ReentrantReadWriteLock;
// Imports ReadWriteLock, the interface that provides separate read and write locks.
import java.util.concurrent.locks.ReadWriteLock;
// Imports Lock, the interface implemented by the read and write lock objects.
import java.util.concurrent.locks.Lock;


// The public class name matches the file name, ReadWriteCounter.java.
public class ReadWriteCounter {
    /*
     * Stores the shared counter value.
     * All access to this field must use the matching read or write lock below.
     * private limits direct access to this class; no external code can change it
     * without calling increment().
     */
    private int count = 0;

    /*
     * Creates one ReentrantReadWriteLock object shared by this counter instance.
     * final means this lock reference will not be changed after initialization.
     *
     * ReadWriteLock is only an interface describing readLock() and writeLock().
     * ReentrantReadWriteLock is the actual implementation created at runtime.
     *
     * "Reentrant" means the same thread may acquire the same read or write lock
     * again when already holding it.
     */
    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    /*
     * Gets the read-lock side from the shared ReadWriteLock object.
     * Multiple threads may hold this lock concurrently while no write lock is held.
     * Both readLock and writeLock refer to the same underlying lock policy:
     * they coordinate with each other instead of operating as unrelated locks.
     */
    private final Lock readLock = lock.readLock();

    /*
     * Gets the write-lock side from the shared ReadWriteLock object.
     * A thread must acquire this lock before changing count.
     * While it is held, all other readers and writers wait.
     */
    private final Lock writeLock = lock.writeLock();

    /*
     * Increments count exactly once for each successful call.
     * The method is public so code outside this class can call it.
     * InterruptedException is declared here because the method signature was
     * written to allow interruption; the current implementation does not actually
     * block or call a method that throws it.
     */
    public void increment() throws InterruptedException {
        // Acquires exclusive write access. Execution waits here if a reader or
        // writer currently owns a conflicting lock.
        writeLock.lock();

        // try/finally ensures that writeLock.unlock() executes even if count++ or
        // other future code inside this block throws an exception.
        try{
            // Reads the current count, adds 1, and writes the new value back.
            // count++ is kept exclusive because the write lock is currently held.
            count++;
            // Thread.sleep(50) is commented out. If enabled, it would pause this
            // thread while still holding the write lock, making writes longer.
            // Thread.sleep(50);
        } finally{
            // Releases this thread's write-lock acquisition so waiting threads may
            // proceed. This is needed even though lock.unlock() is not in try.
            writeLock.unlock();
        }
    }

    /*
     * Returns a snapshot of the current count.
     * Multiple threads may execute this method concurrently because readLock
     * permits concurrent readers whenever no writer is active.
     */
    public int getCount(){
        // Acquires shared read access. If a writer is active, this method waits.
        readLock.lock();
        try{
            // Reads count while the read lock prevents an active writer from changing
            // it. Java returns this value to the calling thread.
            return count;
        } finally{
            // Releases read access even if returning count or another operation
            // inside try throws an exception.
            readLock.unlock();
        }
    }


    /*
     * JVM entry point for the Java application.
     * static means the JVM can call main without creating a ReadWriteCounter
     * object first. String[] args receives command-line arguments.
     * throws InterruptedException is inherited from join()/thread operations:
     * join() can throw it, and main declares that it allows it to propagate.
     */
    public static void main(String[] args) throws InterruptedException {
        // Creates the shared counter object whose lock and count are used by all
        // reader and writer threads in this program.
        ReadWriteCounter counter = new ReadWriteCounter();

        /*
         * Creates a Runnable for reading.
         * Runnable.run() has no direct start method; Thread.start() invokes run()
         * on a new thread.
         * This anonymous inner class captures counter from the surrounding method.
         */
        Runnable readTask = new Runnable() {
            // @Override tells the compiler that this run method implements or
            // overrides the declared Runnable.run() method.
            @Override
            public void run(){
                // Executes the loop body 10 times, with i values from 0 through 9.
                for (int i=0; i<10;i++){
                   // Gets the current thread's name and calls getCount().
                   // getCount() acquires the shared read lock before reading count.
                   // String concatenation converts the integer count to text for display.
                   System.out.println(Thread.currentThread().getName() + " read: " + counter.getCount());
            }
        }
        };

        /*
         * Creates a separate Runnable for writing.
         * Each writer-loop iteration increments count once and prints a notification.
         */
        Runnable writeTask = new Runnable() {
            // Supplies the task that the writer thread will execute.
            @Override
            public void run(){
                // Executes 10 write attempts, with i values from 0 through 9.
                for (int i=0; i<10;i++){
                    try{
                    // Calls increment(), which acquires the write lock, increases
                    // count, and finally releases the write lock.
                    counter.increment();
                    } catch(InterruptedException e){
                      // This catch handles an interruption if increment() is changed
                      // or an implementation throws InterruptedException.
                      // Printing the exception object displays its message and type.
                      System.out.println(e);     
                    }
                   // Prints the writer thread's name after its increment attempt.
                   // Increment should occur normally unless the call was interrupted.
                   System.out.println(Thread.currentThread().getName() + " incremented");
                }
            }
        };

        /*
         * Creates three Thread objects.
         * The first argument is the task to execute.
         * The second argument is the thread name used by Thread.currentThread().
         * Creating a thread only prepares it; no task code runs until start().
         */
        Thread writerThread = new Thread(writeTask, "Writer-Thread");
        Thread readerThread1 = new Thread(readTask, "Reader-Thread1");
        Thread readerThread2 = new Thread(readTask, "Reader-Thread2");

        // Starts the writer thread. It can begin scheduling its run() method immediately.
        writerThread.start();
        // Starts the first reader thread at the same time.
        readerThread1.start();
        // Starts the second reader thread at the same time.
        readerThread2.start();

        /*
         * join() makes main wait until the named thread terminates.
         * Since they may throw InterruptedException, main declares that exception.
         * They are called in this order, but readers can run concurrently even when
         * main waits for the writer first.
         */
        writerThread.join();
        readerThread1.join();
        readerThread2.join();

        /*
         * Runs only after all three tasks finish.
         * getCount() acquires and releases the read lock one final time.
         * The result is normally 10 because the writer increments count ten times.
         */
        System.out.println("Final Count : " + counter.getCount());
}
}