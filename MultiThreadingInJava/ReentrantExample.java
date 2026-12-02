/*
 * ReentrantLock example:
 * A reentrant lock can be acquired more than once by the same thread.
 * In this program, outerMethod() acquires the lock and then calls
 * innerMethod(), which acquires the same lock again. The lock is released
 * once per acquisition, so innerMethod() unlocks its acquisition first,
 * and outerMethod() unlocks the original acquisition afterward.
 */

// Lock is the general interface that defines lock/unlock operations.
import java.util.concurrent.locks.Lock;
// ReentrantLock is the concrete, reentrant implementation used by this class.
import java.util.concurrent.locks.ReentrantLock;
// This import is not used in the current program.
import java.util.concurrent.TimeUnit;


// Yes, Java allows a public class name to start with a lowercase letter:
// ```java
// public class reentrantExample {
// }
// ```
// However, the file name must match the class name exactly:
// ```text
// reentrantExample.java
// Java naming conventions recommend **UpperCamelCase** (for example, `ReentrantExample`). Lowercase public class names are valid but unusual and may reduce readability.

// The public class name must match the file name: ReentrantExample.java.
public class ReentrantExample {

   /*
    * Shared Lock object for the methods in this class.
    * It is final because it is assigned once and should not be replaced.
    * ReentrantLock() creates a lock that the same thread may acquire repeatedly.
    */
   private final Lock lock = new ReentrantLock();

   /* since the lock is reentrant so same thread can repeatedly acquire/hold the lock 
   // lock maintains the count of holding lock
   // each lock call must be paired with unlock call 
   //  Reentrancy of Reentrant lock 
   lock() thread indefinitely wait krta hai lock ke liya,unlock(),tryLock() with and without time,deadlock prevention is automatic,lockInterruptibly()




   /*
    * Demonstrates the first lock acquisition.
    * This method is public so it can be called by main() and by other classes.
    */
   public void outerMethod(){

      System.out.println("Thread initial State before holding lock: " + Thread.currentThread().getState());
      // Acquires the lock. If another thread owns it, this thread waits here.
      lock.lock();// BLOCKED/WAITING STATE mei second thread chla jai ga.

      System.out.println("Thread State after acquiring lock: " + Thread.currentThread().getState());
      try{
        // Runs while outerMethod() owns the lock.
        System.out.println("Outer method");
        // Calls innerMethod() from the same thread. This method will acquire
        // the same reentrant lock again instead of deadlocking.
        innerMethod();
      } finally{
        // Always releases outerMethod()'s lock acquisition.
        // Keeping unlock() in finally also releases the lock if an exception occurs.
        lock.unlock();
      }
   }

   /*
    * Demonstrates reentrant lock acquisition by the same thread that already
    * acquired the lock in outerMethod().
    */
   public void innerMethod(){
      // Deadlock can be occured here 
      // Adds one hold on the reentrant lock for the current thread.
      lock.lock();
      try{
        // Runs while innerMethod() owns its acquisition of the lock.
        System.out.println("Inner method");
      } finally{//release the inner method own lock not outer method's lock
        // Releases the inner acquisition, leaving outerMethod()'s acquisition held.
        lock.unlock();
        //lock.unlock();//IllegalMonitorStateException will occur
      }
   }

   /*
    * Entry point for the Java application.
    * args can contain command-line arguments, though this program does not use it.
    * InterruptedException is declared even though the current code does not
    * perform an operation that throws it.
    */
   public static void  main(String[] args) throws InterruptedException{
       // Creates an instance because outerMethod() is not a static method.
       ReentrantExample example = new ReentrantExample();
       // Starts the example by acquiring the lock in outerMethod().
       example.outerMethod();
    }
}



// `main` is declared `static` because the Java Virtual Machine (JVM) must enter the program before any object of the class exists.

// ### Under the hood

// When you run:

// ```bash
// java ReentrantExample
// ```

// the JVM:

// 1. Loads `ReentrantExample`.
// 2. Initializes the class.
// 3. Searches for this exact entry-point signature:

// ```java
// public static void main(String[] args)
// ```

// 4. Calls it directly as a class method.
// 5. If you create an object inside `main`, that object is created afterward:

// ```java
// ReentrantExample example = new ReentrantExample();
// ```

// The JVM cannot use `new ReentrantExample()` before locating and running `main`, so an instance method would have no object to belong to.

// Your current method:

// ```java
// public static void main(String[] args) throws InterruptedException
// ```

// can be considered:

// ```text
// Class --> static main(String[] args) --> create object --> call instance method
// ```

// ### What happens if `static` is removed?

// ```java
// public void main(String[] args)
// ```

// The class will compile, but running it produces an error similar to:

// ```text
// Error: Main method is not found in class ReentrantExample,
// please define the main method as:
// public static void main(String[] args)
// ```

// That happens because the JVM no longer finds the required class-level entry point.

// ### Why `main` can create the object

// Inside `main`, you instantiate the class:

// ```java
// ReentrantExample example = new ReentrantExample();
// example.outerMethod();
// ```

// Then `outerMethod()` becomes an instance method:

// ```java
// public void outerMethod()
// ```

// It requires the `example` object because it uses that object's `lock` field. Only `main` itself must remain static because it starts execution at the class level.

// Removing `throws InterruptedException` is also safe here because the program does not currently perform any operation that throws it:

// ```java
// public static void main(String[] args)
// ```