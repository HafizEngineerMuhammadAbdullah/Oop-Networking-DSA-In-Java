//  class Thread01 extends Thread{
//     @Override
//     public void run(){
//         for(;;){
//             System.out.println(Thread.currentThread().getName());
//         }
//     } 
// }


// public class Thread01 {
//     @Override
//     public void run(){
//         for(int i=0;i<10;i++){
//             System.out.println(Thread.currentThread().getName());
//         }
//     } 
// }
public class Thread01 {
    public static void main(String... args){
        // Thread01 t1 = new Thread01();
        // ((Thread) t1).start();
        // for(;;){
        //     System.out.println(Thread.currentThread.getName());
        // }
        System.out.println("Hello World!");
        System.out.println(Thread.currentThread().getName());
    }
}



// Ran terminal command: git status --short; git --no-pager diff -- MultiThreadingInJava/Thread01.java

// That message means Java is trying to load a **Class Data Sharing (CDS) archive** that was created by a different HotSpot JVM version or build than the one currently running. The archive is incompatible; it’s usually a runtime/configuration mismatch, not a problem in your program.

// Your `Thread01.java` doesn’t configure or load a shared archive. Check your IDE’s **VM options** or Java environment options for a custom archive setting. You can remove or regenerate that archive using the same JDK build, or run with `-Xshare:off` to disable archive sharing. If the program continues, the message may only be a warning.
