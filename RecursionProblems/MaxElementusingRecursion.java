import java.util.Scanner;
public class MaxElementusingRecursion{
    public static void MaxElement(int[] arr,int size,int max){
        if(size==0)
        {
            System.out.println("\n \t \t \t \t \tThe Maximum Elements in the whole array using Recursion is:..."+"\n \t \t \t \t \t \t"+max);
            return;
        }
         if(max<arr[size-1])
         {
           max=arr[size-1];
           MaxElement(arr,size-1,max);
         }
         else{
         MaxElement(arr,size-1,max);
         }
    }
    public static void main(String[] args){
        Scanner read=new Scanner(System.in);
        System.out.println("\n \t \t \t \t \tProgram to find the Maximum Element using Recursion:...");
        System.out.println("\n \t \t \t \t \t=========================================================");
        System.out.println("\n \t \t \t \t \tEnter the value of size of array:...");
        int size=read.nextInt();
        int[] arr=new int[size];
        //Input the Elements in an Array:
        System.out.println("\n \t \t \t \t \tEnter the Elements in an array:...");
        for(int i=0;i<size;i++)
        {
           arr[i]=read.nextInt();
        }
        System.out.println("\n \t \t \t \t \tOutput the Elements of Array:...");
         for(int i=0;i<size;i++)
        {
           System.out.println(arr[i]+" ");
        }
        int  max=-1234567733;
        MaxElement(arr,size,max);




    }
}