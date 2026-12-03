/*
 * This file demonstrates submitting Runnable tasks to an ExecutorService.
 *
 * A Runnable describes work; it does not create a thread by itself. The
 * ExecutorService manages worker threads and decides which worker runs each task.
 * The three tasks below each print a message, sleep for a randomly chosen time,
 * and then print another message. Their completion order can vary between runs.
 */

// Using an ExecutorService to execute Runnables.
// Executors contains factory methods for creating common kinds of executors.
import java.util.concurrent.Executors;
// ExecutorService is the interface for submitting work and controlling executor life.
import java.util.concurrent.ExecutorService;
// PrintTask class sleeps for a random time from 0 to 5 seconds.
// SecureRandom generates the random sleep duration used by each task.
import java.security.SecureRandom;

/*
 * A task that prints its name, pauses for a random duration, then prints again.
 * Implementing Runnable means this class supplies a run() method that a thread
 * or executor can execute.
 */
class PrintTask implements Runnable
{
   /*
    * One random-number generator is shared by all PrintTask objects.
    * static means the field belongs to the class, not to an individual task.
    * final means this reference is assigned once and will not be replaced.
    */
   private static final SecureRandom generator = new SecureRandom();

   // Number of milliseconds this task sleeps; each task gets its own value.
   private final int sleepTime; // random sleep time for thread

   // Label printed before and after the task's pause.
   private final String taskName;

   // Constructor: called when a PrintTask object is created.
   public PrintTask(String taskName)
   {
      // Save the supplied label in this object's taskName field.
      this.taskName = taskName;

      // pick random sleep time between 0 and 5 seconds
      // nextInt(5000) returns an integer from 0 (inclusive) to 5000 (exclusive).
      // The result is milliseconds, so the possible duration is 0 through 4999 ms.
      sleepTime = generator.nextInt(5000); // milliseconds
   }

   // method run contains the code that a thread will execute.
   // ExecutorService calls run() when a worker begins this task.
   public void run()
   {
      // put thread to sleep for sleepTime amount of time.
      // Sleeping pauses this worker temporarily; it does not stop other workers.
      try
      {
         // %s is replaced by taskName; %d by sleepTime; %n is a platform newline.
         System.out.printf("%s going to sleep for %d milliseconds.%n",
           taskName, sleepTime);

         // Pause the current worker for approximately sleepTime milliseconds.
         // Actual timing can vary because of operating-system scheduling.
         Thread.sleep(sleepTime); // put thread to sleep
      }
      catch (InterruptedException exception)
      {
         /*
          * sleep() throws InterruptedException if this worker is interrupted
          * while sleeping. Printing the exception reports the interruption.
          * Restoring the interrupt flag is important because catching this
          * exception clears that flag. This task does not return early here, so
          * execution continues to the "done sleeping" print below.
          */
         exception.printStackTrace();
         Thread.currentThread().interrupt(); // re-interrupt the thread
      }

      // Print after sleeping, or after the catch block if sleep was interrupted.
      // Thus this message means the sleep attempt ended, not necessarily that the
      // full requested duration elapsed.
      System.out.printf("%s done sleeping%n", taskName);
   }
} // end class PrintTask


/*
 * Application entry point. The JVM invokes main() on the main thread.
 * The ExecutorService runs the PrintTask tasks on its own worker threads.
 */
public class TaskExecutor
{
   // Main Thread
   // The code in main executes in the main thread, which is created by the JVM.
   public static void main(String[] args)
   {
      // Create three separate task objects, each with a distinct output label.
      // Their random sleep times are selected in their constructors.
      PrintTask task1 = new PrintTask("task1");
      PrintTask task2 = new PrintTask("task2");
      PrintTask task3 = new PrintTask("task3");

      // This message is printed by main before it submits the tasks.
      System.out.println("Starting Executor");

      /*
       * Create a cached thread pool.
       * It can reuse idle worker threads and can create additional workers when
       * needed. It is not a fixed-size pool: under a large burst of tasks it may
       * create many threads, so it is not automatically suitable for every workload.
       */
      ExecutorService executorService = Executors.newCachedThreadPool();

      /*
       * Submit the three Runnable objects to the executor.
       * execute() returns without waiting for each task to finish. The executor
       * schedules them on workers; their execution and print order are concurrent
       * and are not guaranteed to match the submission order.
       */
      executorService.execute(task1); // submit task1 for execution
      executorService.execute(task2); // submit task2 for execution
      executorService.execute(task3); // submit task3 for execution

      // notifies the ExecutorService to stop accepting new tasks, but continues
      // executing tasks that have already been submitted.
      /*
       * Graceful shutdown: reject future submissions but let the three submitted
       * tasks finish. shutdown() does not wait for them; it returns to main.
       * The executor shuts down after its submitted work is complete.
       */
      executorService.shutdown();

      /*
       * This illustrates the fact that we cannot predict the order in which the
       * tasks will start or finish, even if we know their creation/submission order.
       * Each task sleeps for a different random duration, and thread scheduling
       * also affects the observed order.
       */

      // main prints this after submissions and shutdown; worker tasks may still run.
      System.out.printf("Tasks started, main ends.%n%n");

      /*
       * main can return while the executor's worker threads finish their tasks.
       * These executor workers are normally non-daemon threads, so the JVM stays
       * alive until their work completes and the executor terminates.
       */
   }
} // end class TaskExecutor