import java.util.Scanner;
public class checkthesortedarray{
        public static boolean isSorted(int[] arr,int size){//=>Time/Space Complexity:O(n)
            if(size==0||size==1)
                return true;
            return (arr[size-1]>=arr[size-2])&&(isSorted(arr,size-1));
        }
        public static void printarr(int[] arr,int size,int i){
            if(i>=size){
                return;
            }
            System.out.print(arr[i]+" ");
            printarr(arr,size,++i);

        }
    public static void main(String[] args){
        Scanner read=new Scanner(System.in);
        System.out.println("\n \t \t \t \t \tProgram to check whether the given array is Sorted or not:...");
        System.out.println("\n \t \t \t \t \t==============================================================");
        // //take the value of n as inputted from the user: 
        // System.out.println("\n \t \t \t \t \t \t Enter the value of n:...");
        // int n=read.nextInt();
        int size;
        System.out.println("\n \t \t \t \t \t \tEnter the value of size of array:...");
        size=read.nextInt();
        int[] arr=new int[size];
        System.out.println("\n \t \t \t \t \t \tEnter the Elements in an array:...");
        for(int i=0;i<size;i++){
            arr[i]=read.nextInt();
        }
        int i=0;
        printarr(arr,size,i);
        if(isSorted(arr,size)){
            System.out.println("\n \t \t \t \t \t \t Given Array is already sorted!");
        }
        else
        {
             System.out.println("\n \t \t \t \t \t Given Array is unsorted!");
        }


    }
} 