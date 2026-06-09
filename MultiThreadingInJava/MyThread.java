public class MyThread extends Thread{
    @Override
    public void run(){
        System.out.println(Thread.currentThread().getName());
        System.out.println("Running");
        try{
            Thread.sleep(2000);
        }
        catch(InterruptedException e){
            System.err.println(e);
        }
    }
    public static void main(String[] args) throws InterruptedException{
         MyThread thread=new MyThread();//New State
         System.out.println(thread.getState());
         thread.start();//Runnable State.
         System.out.println(thread.getState());
         Thread.sleep(100);
       //System.out.println(Thread.currentThread().getState());
         System.out.println(thread.getState());
         thread.join();//main method will wait for terminating(finishing) the Mythread
         System.out.println(thread.getState());
   }
}