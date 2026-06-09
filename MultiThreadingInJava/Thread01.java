 class Thread001 extends Thread{
    @Override
    public void run(){
        for(;;){
            System.out.println(Thread.currentThread().getName());
        }
    } 
}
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
        Thread01 t1 = new Thread01();
        ((Thread) t1).start();
        for(;;){
            System.out.println(Thread.currentThread.getName());
        }
    }
}
