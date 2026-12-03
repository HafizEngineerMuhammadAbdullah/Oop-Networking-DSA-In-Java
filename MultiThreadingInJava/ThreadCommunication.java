/*
 * THREAD COMMUNICATION / PRODUCER-CONSUMER EXAMPLE
 *
 * In a multithreaded program, one thread may produce data while another thread
 * consumes it. Java coordinates such threads with wait(), notify(), and
 * notifyAll().
 *
 * wait():
 *   - Can only be called when the current thread owns the object's synchronized
 *     monitor (lock).
 *   - Releases that monitor while waiting.
 *   - Puts the current thread into the object's wait set.
 *
 * notify():
 *   - Wakes one arbitrary thread waiting on the same object.
 *   - The awakened thread does not immediately run; it must reacquire the lock.
 *
 * notifyAll():
 *   - Wakes all threads waiting on the same object.
 *   - It can be safer than notify() when several wait conditions exist.
 *
 * This example uses wait() to avoid busy-waiting. Instead of repeatedly checking
 * a condition in a tight loop while holding the CPU, a thread waits until another
 * thread changes the shared state and sends a notification.
 *
 * Urdu meanings:
 * - Notify = مطلع کرنا (mutla karna) or اطلاع دینا (ittila dena).
 * - Notification = اطلاع (ittila) or نوٹیفکیشن.
 * - Accomplish = مکمل کرنا (mukammal karna) or حاصل کرنا (hasil karna).
 */


/*
 * SharedResource is the shared buffer between the producer and consumer.
 * Both methods are synchronized, so producer and consumer operations use the
 * intrinsic lock of this exact SharedResource object.
 */
class SharedResource {
    // data stores the integer value currently supplied by the producer.
    private int data;

    /*
     * hasData acts as the one-slot buffer status:
     * - false means the buffer is empty and the consumer must wait.
 *   - true means a value is waiting and the producer must wait.
     */
    private boolean hasData;

    /*
     * produces one integer and stores it in this shared buffer.
     * synchronized means only one thread may enter this method while holding
     * SharedResource's lock. It also gives wait() and notify() a valid context.
     */
    public synchronized void produce(int value){
        /*
         * while is used instead of if so the thread rechecks hasData after waking.
         * A thread may wake due to interruption or an unrelated notification, so
         * reaching the code after wait() does not guarantee hasData is false.
         */
        while(hasData){
            try{
                /*
                 * wait() releases the SharedResource lock and pauses this producer.
                 * The producer remains in the wait set until notify() or notifyAll()
                 * is called on this object.
                 */
                wait();
            } catch(InterruptedException e){
                /*
                 * InterruptedException occurs if another thread interrupts the wait.
                 * interrupt() restores the thread's interrupted status so interruption
                 * is not silently discarded and outer code can observe it later.
                 */
                Thread.currentThread().interrupt();
            }
        }
            // This executes only after hasData has become false.
            // Assign the argument value, such as 0 through 9, to shared data.
            data = value;
            // Mark the buffer as full so the producer will wait on the next call.
            hasData = true;
            // Print the produced value after updating both shared fields.
            System.out.println("Produced: " + data);
            /*
             * notify() wakes one thread waiting on this SharedResource object.
             * In this program, it should generally wake the consumer, although
             * Java does not guarantee which waiting thread gets selected.
             * The awakened consumer is still required to reacquire this method's lock.
             */
            notify();
    }

    /*
     * consumes the current buffer value.
     * synchronized prevents the consumer from reading while produce() or another
     * synchronized method is modifying the shared fields.
     */
    public synchronized int consume(){
        /*
         * If hasData is false, no value is currently available.
         * while rechecks this condition after every wake-up.
         */
        while(!hasData){
            try{
                /*
                 * wait() releases the SharedResource lock and suspends this consumer.
                 * The producer can now enter produce() and create data.
                 */
                wait();
            } catch(InterruptedException e){
                /*
                 * Restore the consumer's interrupted status after it is interrupted
                 * while waiting. The consume loop can recheck !hasData afterward.
                 */
                Thread.currentThread().interrupt();
            }
        }
            // Mark the buffer empty before returning, making it available for a producer.
            hasData = false;
            // Print the value that was removed or consumed from the shared buffer.
            System.out.println("Consumed: " + data);
            /*
             * Wake one thread waiting on this SharedResource object.
             * This normally allows the producer to resume and place another value.
             */
            notify();
            // Return the consumed value to the Consumer Runnable's run() method.
            // This occurs after hasData was set to false and before the next call.
            return data;
    }
}


/*
 * Producer implements Runnable, making it suitable for a Thread object.
 * Its only responsibility is to call resource.produce() multiple times.
 */
class Producer implements Runnable {

   /*
    * The producer stores a reference to the SharedResource object.
    * private prevents unrelated classes from changing this reference directly.
    * It is not declared final here, so it could be reassigned inside the class.
    */
   private SharedResource resource;


   /*
    * Constructor receives the shared buffer and stores it in this Producer.
    * this.resource refers to the instance field.
    * resource refers to the constructor parameter.
    */
   public Producer(SharedResource resource){
     this.resource = resource;
   }


   /*
    * @Override confirms that run() implements Runnable's abstract run method.
    * Thread.start() invokes this method on a newly started thread.
    */
   @Override
   public void run(){
    /*
     * Repeat exactly ten times.
     * i starts at 0, increases after each iteration, and stops at i == 10.
     * Therefore, the producer calls produce() with values 0 through 9.
     */
    for(int i=0; i < 10; i++){
      // Send the current loop value to the shared resource.
      // produce() waits if the consumer has not consumed the previous value.
      resource.produce(i);
    //   A separate produced-value print is commented out because produce()
    //   already prints "Produced: " followed by the shared data.
    }

   }
}



/*
 * Consumer implements Runnable, making it suitable for a separate Thread.
 * It repeatedly asks SharedResource for the next available value.
 */
class Consumer implements Runnable {

   /*
    * Stores a reference to the same SharedResource object used by the producer.
    * Both tasks must receive the exact same object for their wait/notify calls
    * to coordinate the same monitor and shared data fields.
    */
   private SharedResource resource;


   /*
    * Constructor stores the shared buffer in this consumer instance.
    */
   public Consumer(SharedResource resource){
     this.resource = resource;
   }


   // @Override confirms that this run() method implements Runnable.run().
   @Override
   public void run(){
    /*
     * Repeat exactly ten times, matching the producer's ten operations.
     * i begins at 0 and increases by 1 until i is no longer less than 10.
     */
    for(int i=0; i < 10; i++){
      // Block or wait until a value exists, then consume it and return its value.
      int value = resource.consume();
    //   The consumed value could be printed here, but consume() already prints
    //   "Consumed: " followed by the shared data.
    }
   }
}

/*
 * Public class name matches ThreadCommunication.java.
 * This class contains the application entry point and creates the threads.
 */
public class ThreadCommunication {

    /*
     * main is static because the JVM calls it directly before an instance of
     * ThreadCommunication can be created. String[] args contains command-line
     * arguments, although this program does not use it.
     */
    public static void main(String[] args){

            /*
             * Create one SharedResource object.
             * This same object is passed to both the producer and consumer so
             * they share data, hasData, and the same synchronized monitor.
             */
            SharedResource resource = new SharedResource();

            /*
             * Create the producer Thread.
             * new Producer(resource) creates the producer task.
             * new Thread(task) wraps that task in a thread.
             * At this point, the thread exists but its run() method has not executed.
             */
            Thread producerThread = new Thread(new Producer(resource));
            /*
             * Create the consumer Thread in the same way.
             * Both threads receive tasks that refer to the same SharedResource.
             */
            Thread consumerThread = new Thread(new Consumer(resource));

            // Start the producer. Thread.start() schedules Producer.run() on a new thread.
            producerThread.start();
            // Start the consumer. Its scheduling is independent of the producer.
            consumerThread.start();

            /*
             * At this point main() may finish while producer and consumer continue.
             * In Java, the JVM normally remains running while non-daemon threads
             * remain alive. Since producer and consumer complete ten operations,
             * each thread exits and the program then terminates.
             */
    }
}


// Thread Safety Notes:
// - The SharedResource class is thread-safe because its methods are synchronized.
// - The producer and consumer threads coordinate access to the shared data using wait() and notify().


// Thread Safety :-
// any object or code that is known as thread safe when it guarantees that no issue/data inconsistency/unpredictable/unexpected result or race condition will  when multiple threads are accessing/modifying that particular blcok of code or object using Synchronized,Reentrant Lock,ReadWriteLock,wait(),notify(),notifyAll()