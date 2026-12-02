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

// The public class name must match the file name: UnfairLockExample.java.
public class UnfairLockExample {

   /*
    * Shared Lock object for the methods in this class.
    * It is final because it is assigned once and should not be replaced.
    * ReentrantLock() creates a lock that the same thread may acquire repeatedly.
    */
   private final Lock unfairLock = new ReentrantLock(true);//to get fairness in locking, we can use ReentrantLock(true) constructor to create a fair lock. By default, ReentrantLock is unfair.
   // Every thread will get Cpu time
   // 🤑 Disadvantages of Locking Using Sysnchronized Method    
   // In Synchronized method , Fairness is not guaranteed,IT CAUSES indefinite blocking!,no interruptibility!,Read/Write Lock Problem   

   // since the lock is reentrant so same thread can repeatedly acquire/hold the lock 
   // lock maintains the count of holding lock
   // each lock call must be paired with unlock call 
   //  Reentrancy of Reentrant lock 
   //lock() thread indefinitely wait krta hai lock ke liya,unlock(),tryLock() with and without time,deadlock prevention is automatic,lockInterruptibly()


   // Fairness in Locking : Order determine  kia jata ke konse thread ko lock milai ga
//    Fairness mei jis order mei thread request kia lock ke liya usi order mei thread ko lock milta hai
//    Unfairness mei thread ko lock milta hai chahe wo thread ne pehle request kia ho ya baad mei kia ho   
  
   public void accessResource(){

      // Acquires the lock. If another thread owns it, this thread waits here.
      unfairLock.lock();// BLOCKED/WAITING STATE mei second thread chla jai ga.
      try{
        // Runs while outerMethod() owns the lock.
        System.out.println(Thread.currentThread().getName() + " acquired the lock.");
        Thread.sleep(1000);
      } catch(InterruptedException e){
        Thread.currentThread().interrupt();
      } 
      finally{
        // Always releases lock acquisition.
        // Keeping unlock() in finally also releases the lock if an exception occurs.
        unfairLock.unlock();
        System.out.println(Thread.currentThread().getName() + " released the lock.");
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
       UnfairLockExample example = new UnfairLockExample ();
       Runnable task = new Runnable () {
         @Override 
         public void run(){
            example.accessResource();
         }
       };

       Thread thread1 = new Thread(task, "Thread-1");
       Thread thread2 = new Thread(task, "Thread-2");
       Thread thread3 = new Thread(task, "Thread-3");


       try{
       thread1.start();
       Thread.sleep(50);//to ensure that thread1 acquires the lock first
       thread2.start();
       Thread.sleep(50);//to ensure that thread2 acquires the lock secondly
       thread3.start(); 
       } catch(Exception e){
        System.out.println(e);
       } finally{
        thread1.join();
        thread2.join();
        thread3.join();
       }
    }
}
