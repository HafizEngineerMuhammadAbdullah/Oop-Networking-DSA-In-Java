// import java.util.Scanner;
// // import java.util.system;
// public class TowerofHanoi{
//     public static void TOH(int n,String src,String help,String dest){//n=>number of disks.
//         if(n==1){
//             System.out.println("transfer disk"+n+"from"+src+"to"+dest);
//             return;
//         }
//         TOH(n-1,src,dest,help);
//         System.out.println("transfer disk"+n+"from"+src+"to"+dest);
//         TOH(n-1,help,src,dest);
//     }
//     public static void main(String[] args){
//             Scanner read=new Scanner(System.in);
//             System.out.println("\n \t \t \t \t \tProgram of Tower of Hanoi:...");
//             System.out.println("\n \t \t \t \t \t==============================");
//             System.out.println("\n \t \t \t \t \tEnter the value of n:...");
//             int n=read.nextInt();
//             TOH(n,"S","H","D");

//     }
// }
 import java.util.Scanner;
 //Towers of Hanoi Solution with a recursive method:
  public class TowerofHanoi{
      //Recursively move disks between towers:
     public static void solveTowers(int disks,String srcpeg,String helppeg,String destpeg){//n=>number of disks.
         if(disks==1){
             System.out.printf("%n%s-->%s",srcpeg,destpeg);
             return;
         }
         solveTowers(disks-1,srcpeg,destpeg,helppeg);
         System.out.printf("%n%s-->%s",srcpeg,helppeg,destpeg);
         solveTowers(disks-1,helppeg,srcpeg,destpeg);
     }
     public static void main(String[] args){
             Scanner read=new Scanner(System.in);
             System.out.println("\n \t \t \t \t \tProgram of Tower of Hanoi:...");
             System.out.println("\n \t \t \t \t \t==============================");
             System.out.println("\n \t \t \t \t \tEnter the value of number of disks...");
             int n=read.nextInt();
             solveTowers(n,"S","H","D");

     }
 }
