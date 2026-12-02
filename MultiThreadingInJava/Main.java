import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.TimeUnit;


class BankAccount{
   
   private int balance = 100;

   // chabi/key
   private final Lock lock = new ReentrantLock();//Lock is an interface and ReentrantLock is a class that implements the Lock interface. It provides more advanced locking capabilities compared to intrinsic locks (synchronized blocks/methods).
   // Thread2 can't modify or wait or change or access the shared or common resources like variable/memory block until the Thread1 exit completely from the critical section including sleep method or leave the critical section or resources
   // public synchronized void withDraw(int amount){
   public void withDraw(int amount){
      System.out.println(Thread.currentThread().getName() + " attempting to withdraw amount " + amount);
    //   lock.tryLock() acquires the lock if it is free/available at the time of invocation,returns immediately with the value true otherwise return false.
    //   if(lock.tryLock()){
    // Indefinite Wait is prevented
    try{
        if(lock.tryLock(1000,TimeUnit.MILLISECONDS)){
          try{
            // manipulate protected state
              if(balance >= amount){
                  System.out.println(Thread.currentThread().getName() + " proceeding with withdrawal amount...");
                  try{
                      Thread.sleep(3000);//simulate time taken to process the transaction
                  } catch(InterruptedException e){
                      System.out.println(e);
                      Thread.currentThread().interrupt();
                  }
                // Maintaining/Cleaning up the interrupted status of the thread after catching InterruptedException is important because it allows other parts of the code to be aware that the thread was interrupted. If you don't set the interrupted status again, other code that checks for interruption may not behave as expected, potentially leading to issues in thread management and responsiveness.
                  if(Thread.currentThread().isInterrupted()){
                        System.out.println(Thread.currentThread().getName() + " was interrupted during withdrawal.");
                        return;
                  }

                  balance -= amount;
                  System.out.println(Thread.currentThread().getName() + " completed withdrawal. Remaining balance " + this.balance);
              } else{
                  System.out.println(Thread.currentThread().getName() + " insufficient balance!");
              }
          } finally{
              lock.unlock();//free the available lock
          }
      } else{
            // perform alternative actions
          System.out.println(Thread.currentThread().getName() + " could not acquire lock, will try again later.");
      }
    } catch(InterruptedException e){
        System.out.println(Thread.currentThread().getName() + " was interrupted while waiting for the lock.");
        Thread.currentThread().interrupt(); // Restore the interrupted status
    }
     
//       if(balance >= amount){
//            System.out.println(Thread.currentThread().getName() + " proceeding with withdrawal amount...");
//            try{
//            Thread.sleep(3000);
//            } catch(InterruptedException e){
//                System.out.println(e);
//            }

//            balance -= amount;
//             System.out.println(Thread.currentThread().getName() + " completed withdrawal. Remaining balance " + this.balance);
//       } else{
//  System.out.println(Thread.currentThread().getName() + " insufficient balance!");
//       }
   }
}

public class Main{
   public static void  main(String[] args) throws InterruptedException{
        BankAccount bankaccount = new BankAccount();
        // Creating Object of Runnable interface using anonymous class to implement run() method
        Runnable task = new Runnable() {
            @Override
            public void run(){
                bankaccount.withDraw(50);
            }
        };
        Thread thread1 = new Thread(task, "Thread-1");
        Thread thread2 = new Thread(task, "Thread-2");
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();
    }
}