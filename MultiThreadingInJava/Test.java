class MyThread extends Thread {

     private Counter counter;

    public MyThread(Counter counter){
        this.counter = counter;
    }

    @Override 
    public void run(){
        for(int i=0; i<1000;i++){
            this.counter.increment();
        }
    }
}


// synchronization prevents race conditions, where the outcome of operations depends on the timing of thread execution. It is the capability to control the access of multiple threads to any shared resource

// To understand why `synchronized` is necessary, you have to look at what `count++` actually does internally. It is not one single atomic action; it is three distinct steps:

// 1.  Read the current value of `count`.
// 2.  Increment that value.
// 3.  Write the new value back to memory.

// The Race Condition:
// Imagine `count` is currently 100, and two threads run `count++` at the same time:

// •	Thread A reads the value: 100.
// •	Thread B reads the value: 100.
// •	Thread A increments it to 101.
// •	Thread B increments it to 101.
// •	Thread A writes back: 101.
// •	Thread B writes back: 101.

// The Problem: The count should be 102 because two threads incremented it, but it's only 101 because they both read the same initial value and overwrote each other's work! The `synchronized` keyword ensures only one thread can complete all three steps at a time

class Counter{
    private int count = 0;
    
    // this is the part of our program where common data is accessing/modifying or shared by multiple threads,that part of program is said to be a critical section, so we need to synchronize this method to ensure that only one thread can access it at a time. This will prevent race conditions and ensure that the final value of count is correct.
    // Output is depend on relative timing of threads, so we need to synchronize this method to ensure that only one thread can access it at a time. This will prevent race conditions and ensure that the final value of count is correct.
    // Threads are independent and run concurrently, so we need to synchronize this method to ensure that only one thread can access it at a time. This will prevent race conditions and ensure that the final value of count is correct/unpredictable.

    // RACE CONDITION: A race condition occurs when two or more threads access shared data and try to change it at the same time. Because the thread scheduling algorithm can swap between threads at any time, you don't know the order in which the threads will attempt to access the shared data. Therefore, the result of the change is dependent on the thread scheduling algorithm, which can lead to unpredictable results.
    //MUTUAL EXCLUSION: Mutual exclusion is a property of concurrency control, which is instituted for the purpose of preventing race conditions. It is the requirement that one thread must wait until another thread finishes using a shared resource before it can access that resource. In Java, this is achieved using synchronized methods or synchronized blocks.
    // MUTUAL means that only one thread can access the shared resource at a time, and EXCLUSION means that other threads are excluded from accessing the shared resource while it is being used by another thread. This ensures that the shared resource is accessed in a controlled manner, preventing race conditions and ensuring data consistency.
    // MUTUAL means bahmi relationship between threads and EXCLUSION means preventing other threads from accessing the shared resource while it is being used by another thread. This ensures that the shared resource is accessed in a controlled manner, preventing race conditions and ensuring data consistency.
    public synchronized void increment(){
        // TO ENSURE THAT ONLY ONE THREAD CAN ACCESS THIS METHOD AT A TIME, WE WILL USE SYNCHRONIZED KEYWORD.
        // Synchronized methods are used to control access to an object by multiple threads. When a thread invokes a synchronized method, it automatically acquires the intrinsic lock (or monitor) for that method's object and releases it when the method returns.
        // This ensures that only one thread can execute the synchronized method at a time, preventing race conditions and ensuring thread safety.
        // In this case, the increment() method is synchronized to ensure that only one thread can increment the count variable at a time. This prevents race conditions and ensures that the final value of count is correct.
        // If we remove the synchronized keyword, both threads can access the increment() method concurrently, leading to a race condition and an incorrect final value of count.
        // because both threads accessing the same shared resources at a time/concurrently,so we will get a race condtion as the critical section is open to both the threads
        // Synchronized Block
        // synchronized(this){//talking about one instance  
        //     count++;
        // }  
        count++;
    }

    public int getCount(){
        return count;
    }
}

public class Test{
     public static void main(String[] args){
        Counter counter = new Counter();// common/shared resources shred by both threads
        // Both threads will share the same counter object and will increment the counter variable.
        MyThread thread1 = new MyThread(counter);
        MyThread thread2 = new MyThread(counter);
        // Start the threads. Both threads will run concurrently and increment the counter variable.
        thread1.start();
        thread2.start();
        try{
             thread1.join();
             thread2.join();
        } catch(Exception e){
            System.out.println(e);
        }
        System.out.println("Total Counter : " + counter.getCount());//no surity of getting 2000 as output because both threads are sharing the same counter object and incrementing the counter variable concurrently.
    }
}