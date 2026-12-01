
class MyThread implements Runnable{
    // private final int id;
    // MyThread(int id){
    //   this.id = id;
    // }
     @Override 
     public void run(){
        // System.out.printf("Runnable and it's id %d", id);
         System.out.printf("Runnable and it's id");
     }
}


public class MutlithreadingviaRunnable{
    public static void main(String... args){
        MyThread thread = new MyThread();
        Thread t = new Thread(thread,"MyThread"); //NEW STATE
        t.start();//RUNNABLE STATE
        // TERMINATED STATE


        System.out.println("Thread");

    }
}