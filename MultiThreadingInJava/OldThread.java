public class OldThread extends Thread{


    public OldThread(String name){
        // set uour own name for the thread using setName() method of Thread class otherwise JVM will assign default name to the thread like Thread-0, Thread-1, Thread-2 etc.
        // Call the Super Class Constructor to set new Name for the thread
        super(name);
    }
    @Override 
    public void run(){
        while(true){
            System.out.println("Hello World !...");
        }
    }

    public static void main(String[] args)throws InterruptedException{
        // 1.User Thread(Perform Useful Work According to our Business Logic)
        // . The JVM waits for all user threads to finish before shutting down.
        OldThread t1 = new OldThread("MyThread-1");
        t1.setDaemon(true);
        // OldThread t2 = new OldThread("MyThread-2");
        // 2.DAEMON THREADS
        // Low-priority background threads
        // EXECUTE process in background like Garbage Collector in Java
        // JVM will not wait for it until all user threads finished executing

        t1.start();
        System.out.println("Main Thread Done !...");//Gooli Maro Daemon Threads ko
        // t2.start();
        // Thread Methods
        // start(),run(),sleep(),join(),setPriority(),interrupt(),yield(),setDaemon()
    }
}