public class NewThread extends Thread{


    public NewThread(String name){
        // set uour own name for the thread using setName() method of Thread class otherwise JVM will assign default name to the thread like Thread-0, Thread-1, Thread-2 etc.
        // Call the Super Class Constructor to set new Name for the thread
        super(name);
    }
    @Override 
    public void run(){
        // for(int i=0; i<5; i++){
        //     System.out.println(Thread.currentThread().getName() + " - Priority: " + Thread.currentThread().getPriority() + " - count: " + i);
            // try{
            // Thread.sleep(1000);//current thread execution will be paused/suspend for a specified interval/period of time
            // System.out.println("Thread is running...!");
            // } catch(InterruptedException e){//InterruptedException belongs to the class java.lang.InterruptedException;
            //     // throw new RuntimeException(e);
            //     System.out.println("Thread Interrupted: " + e);
            // }
            for(int i=0; i<5;i++){
                System.out.println(Thread.currentThread().getName() + " is running...");
                Thread.yield();//a hint to scheduler that the current thread is willing to yield it's current use of a processor/to give chance to another thread.Scheduler is free to ignore this hint
            }
    //    System.out.println(i);
    //     }
    }

    public static void main(String[] args)throws InterruptedException{
        NewThread t1 = new NewThread("MyThread-1");
        NewThread t2 = new NewThread("MyThread-2");
        // t1.setPriority(Thread.MIN_PRIORITY);
        // NewThread low = new NewThread("Low Priority Thread");
        // NewThread medium = new NewThread("Medium Priority Thread");
        // NewThread high = new NewThread("High Priority Thread");
        // priority provide hint to JVM to handle the thread with respect to its priority. It is not guaranteed that JVM will follow the priority of thread strictly.
        // low.setPriority(Thread.MIN_PRIORITY);//priority of thread is set to minimum not strictly 1 but it is 1-10 range and 1 is minimum priority
        // medium.setPriority(Thread.NORM_PRIORITY);// priority of thread is set to normal not strictly 5 but it is 1-10 range and 5 is normal priority
        // high.setPriority(Thread.MAX_PRIORITY);// priority of thread is set to maximum not strictly 10 but it is 1-10 range and 10 is maximum priority
        // low.start();
        // medium.start();
        // high.start();
        t1.start();
        t2.start();
        //t1.interrupt();//interrupted by main method
        // Current Thread will wait for termination of t1 thread
        //t1.join();//Main Thread will pause/suspend for t1 to get finished!
        // System.out.println("Thread is finished!");
        // Thread Methods
        // start(),run(),sleep(),join(),setPriority(),interrupt(),yield(),setDaemon()
    }
}