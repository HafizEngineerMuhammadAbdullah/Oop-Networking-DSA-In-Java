// public class MainThread{
//     public static void main(String[] args){
//         Thread01 thread=new Thread01();
//         //Thread t1=new Thread(thread);
//         thread.start();
//         //thread.start();
//         //follow the random order(not obey the sequential order),
//         for(int i=0;i<10;i++)
//          System.out.println(Thread.currentThread().getName());
//
//     }
// }
public class MainThread{
    public static void main(String[] args){
        Thread01 thread=new Thread01();//New state.
        Thread t1=new Thread(thread);
        t1.start();//Runnable state.
        //thread.start();
        //follow the random order(not obey the sequential order),
        for(int i=0;i<10;i++)
         System.out.println(Thread.currentThread().getName());

       
    }
}