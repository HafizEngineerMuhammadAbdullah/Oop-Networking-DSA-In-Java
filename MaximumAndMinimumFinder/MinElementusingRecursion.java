import java.util.Scanner;
public class MinElementusingRecursion{
    public static void MinElement(int[] arr,int size){
        if(size==0){
          System.out.println("\n \t \t \t \t \t \t \t \t The Minimum Element in the whole array using Recursion is"+"\n \t \t \t \t \t \t"+min);
          return;
        }
        if(min>arr[size-1]){
            min=arr[size-1];
            MinElement(arr,size-1);
        }
        MinElement(arr,size-1);
        }  
       public void inputarr(int[] arr,int size,int i){
            if(i>=size){
                return;
            }
            arr[i]=read.nextInt();
            inputarr(arr,size,++i);
        } 
        public void printarr(int[] arr,int size,int i){
            if(i>=size){
                return;
            }
            System.out.print(arr[i++]+" ");
            printarr(arr,size,i);
        }    

    }
    public static void main(String[] args){
        Scanner read=new Scanner(System.in);
        System.out.println("\n \t \t \t \t \t \t Program to find and print the Minimum Element of the array using Recursion:...");
        System.out.println("\n \t \t \t \t \t \t================================================================================");
        int i=0,size;
        System.out.println("\n \t \t \t \t \t Enter the value of size of array:...");
        size=read.nextInt();
        int[] arr=new int[size];
        //take the Elements of Array as Inputted from the User:
        inputarr(arr,size,i);
        printarr(arr,size,i);
        MinElement(arr,size);

    }
}