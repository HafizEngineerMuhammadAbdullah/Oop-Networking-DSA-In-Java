// Collection of Pre-initialized threads that are ready to perform a task
// 1.Resource Management:- Creating and Destroying thread can be overhead/expensive for each task
// 2.Response Time :- Increase response time as the threads are not creating from scratch.
// 3.Control over thread count :- Limit/bound the total/maximum no of threads
// Clarification: "pre-initialized" is a simplified description. Many executors
// create workers on demand, then reuse them; a pool does not always start every
// worker before the first task is submitted. Reuse can reduce task-start overhead.

/*
 * THREAD POOLS IN JAVA
 *
 * A thread pool is a group of worker threads managed by an executor. Instead
 * of creating a new thread for every task, an application submits tasks to the
 * executor. Available workers pick up tasks, run them, and then become
 * available for later tasks.
 *
 * A pool is not a special kind of thread. A pool is a way to manage threads.
 * Executors.newFixedThreadPool(...) uses platform threads by default and
 * reuses them. Java 21+ also provides virtual threads, which are a different
 * kind of thread and are usually created per task rather than pooled.
 *
 * WHY USE A POOL INSTEAD OF CREATING A PLATFORM THREAD FOR EVERY TASK?
 *
 * - Reuse: Creating a platform thread has costs (setup, memory, scheduling).
 *   A worker can process many submitted tasks during its lifetime.
 * - Concurrency control: A fixed-size pool limits how many tasks can execute
 *   at the same time. This can prevent a burst of tasks from creating an
 *   excessive number of platform threads and overwhelming the machine or a
 *   dependent service such as a database.
 * - Task management: An executor accepts tasks, schedules them, and provides
 *   lifecycle operations such as orderly shutdown.
 * - Responsiveness: If a worker is already available, it can start a task
 *   without first creating a new platform thread. This is most useful when
 *   tasks are frequent and relatively short.
 *
 * A pool does not make an individual task run faster, and it does not guarantee
 * that every task starts immediately. If all workers are busy, new tasks wait
 * in a queue. Queueing can increase latency, so pool size and queue policy
 * should be chosen for the workload and measured in the real application.
 *
 * WHEN A POOL IS USEFUL
 *
 * - Many independent, short-lived or repeated tasks.
 * - CPU-heavy work where the number of simultaneously running tasks should be
 *   kept near the number of available processor cores.
 * - Workloads where the application must cap concurrency to protect another
 *   resource, for example limiting simultaneous requests to a service.
 *
 * For blocking work, such as waiting for network or file I/O, a worker can be
 * occupied while it is not using the CPU. The appropriate number of workers
 * depends on how long tasks block, the hardware, and other system limits; do
 * not choose a large number blindly.
 *
 * IMPORTANT FIXED-POOL CAVEAT:
 *
 * Executors.newFixedThreadPool(n) limits the number of worker threads to n,
 * but its built-in work queue is unbounded. If tasks arrive faster than they
 * finish, queued tasks can consume increasing memory and wait a long time.
 * Production services with potentially unbounded submissions may need a
 * ThreadPoolExecutor with an explicitly bounded queue and a deliberate
 * rejection/backpressure policy.
 *
 * PLATFORM THREADS AND VIRTUAL THREADS
 *
 * Platform threads are the traditional Java threads backed by operating-system
 * threads. They are relatively costly compared with virtual threads, so pooling
 * platform threads is often a sensible way to reuse a bounded number of them.
 *
 * Virtual threads (available as a final feature starting in Java 21) are
 * lightweight Java threads designed for large numbers of tasks that spend much
 * of their time blocked, especially on supported I/O operations. For that kind
 * of workload, the usual recommendation is often one virtual thread per task,
 * using Executors.newVirtualThreadPerTaskExecutor(), rather than pooling a
 * small number of virtual threads. A virtual-thread-per-task executor still
 * needs to be closed/shut down; virtual threads do not remove limits on memory,
 * database connections, remote services, or other resources.
 *
 * Virtual threads do not make CPU-bound work execute faster than the available
 * processors. Use an appropriate CPU concurrency limit for CPU-heavy work.
 * Do not assume that virtual threads are available in Java versions earlier
 * than 21; this example uses the older, widely available platform-thread pool.
 *
 * GOOD PRACTICES
 *
 * - Always shut down an ExecutorService when it is no longer needed, or its
 *   worker threads may keep the application alive.
 * - Keep tasks independent where possible. If tasks share mutable data, protect
 *   that data with appropriate synchronization or thread-safe structures.
 * - Handle interruption by restoring the interrupt status when catching
 *   InterruptedException if the current method cannot propagate it.
 * - Avoid waiting for a task submitted to the same small pool when all workers
 *   are themselves blocked waiting for other tasks in that pool; this can
 *   exhaust the workers and prevent the queued tasks from ever starting.
 *
 * EXECUTION FLOW OF THIS EXAMPLE
 *
 * 1. main creates a pool with three reusable worker threads.
 * 2. main submits six tasks. Submitting a task does not run it on main.
 * 3. Up to three tasks run concurrently; remaining tasks wait in the queue.
 * 4. A worker completes a task and can take another queued task.
 * 5. shutdown() stops accepting new tasks but lets submitted tasks finish.
 * 6. awaitTermination() makes main wait for completion for up to ten seconds.
 */

// Imports the ExecutorService API used to submit work and manage pool shutdown.
import java.util.concurrent.ExecutorService;
// Imports the utility factory that creates a fixed-size thread pool.
import java.util.concurrent.Executors;
// Imports a time unit so the awaitTermination timeout is clear and readable.
import java.util.concurrent.TimeUnit;
// Imports List because shutdownNow() returns tasks that were queued but not started.
import java.util.List;

// The public class name must match this source file: ThreadPool.java.
public class ThreadPool {

    // The JVM calls main to start this program; it does not need a ThreadPool object.
    public static void main(String[] args) {
        /*
         * Create an ExecutorService with three worker threads.
         * The executor creates/reuses platform threads as needed.
         * Three is just an example size, not a universal best setting.
         */
        ExecutorService executor = Executors.newFixedThreadPool(3);

        /*
         * Submit six separate tasks, identified by taskId values 1 through 6.
         * Since there are three workers, at most three tasks run simultaneously;
         * other submitted tasks wait until a worker is available.
         */
        for (int i = 1; i <= 6; i++) {
            /*
             * Copy i into a final local value so the lambda captures the ID for
             * this particular iteration. Each task then prints its own taskId.
             */
            final int taskId = i;

            /*
             * execute() submits this Runnable to the executor and returns without
             * waiting for the task to finish. A pool worker runs the lambda later.
             */
            executor.execute(() -> {
                // Identify the task and the worker thread currently executing it.
                System.out.println("Task " + taskId + " is running on "
                        + Thread.currentThread().getName());

                /*
                 * Briefly pause to make it easier to observe several tasks being
                 * assigned across the available workers. sleep() blocks this
                 * worker temporarily; it is only for demonstration, not required
                 * for normal thread-pool use.
                 */
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    /*
                     * Restore the interrupted status because sleep() clears it
                     * when throwing InterruptedException. This lets higher-level
                     * code or the executor observe that cancellation was requested.
                     */
                    Thread.currentThread().interrupt();
                    System.out.println("Task " + taskId + " was interrupted.");
                }
            });
        }

        /*
         * Graceful shutdown: no new tasks can be submitted after this call,
         * but the six tasks already submitted are allowed to finish.
         * This does not itself wait for those tasks to complete.
         */
        executor.shutdown();

        try {
            /*
             * Make main wait for up to ten seconds for submitted tasks to finish.
             * awaitTermination returns true if the executor terminates in time,
             * or false if the timeout expires first.
             */
            boolean finished = executor.awaitTermination(10, TimeUnit.SECONDS);

            if (!finished) {
                /*
                 * Request an immediate stop if graceful completion took too long.
                 * shutdownNow() interrupts running tasks where possible and
                 * returns tasks that were waiting in the queue and never started.
                 * Interruption is a request; task code must cooperate with it.
                 */
                List<Runnable> notStartedTasks = executor.shutdownNow();
                System.out.println("Timed out; tasks not started: "
                        + notStartedTasks.size());
            }
        } catch (InterruptedException e) {
            /*
             * main was interrupted while waiting. Request shutdown, then restore
             * its interrupted status instead of swallowing the interruption.
             */
            executor.shutdownNow();
            Thread.currentThread().interrupt();
            System.out.println("Main thread was interrupted while waiting.");
        }
    }
}
