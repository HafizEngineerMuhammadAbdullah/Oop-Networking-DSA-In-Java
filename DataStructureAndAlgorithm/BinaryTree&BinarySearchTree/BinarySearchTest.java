//BinarySearch:
import java.util.Arrays;
import java.util.Scanner;
import java.security.SecureRandom;
public class BinarySearchTest{
    public static int binarysearch(int[] arr,int key){
      int low=0;
      int high=arr.length-1;
      int middle=(low+high+1)/2;
      int location=-1;
      do{
        System.out.println(remainingElements(arr,low,high));
        for(int i=0;i<middle;i++)
        System.out.print(" ");
        System.out.println(" * ");
        if(key==arr[middle]){
            location=middle;
        }
        else if(key<arr[middle]){
            high=middle-1;
        }
        else{
            low=middle+1;
        }
        middle=(low+high+1)/2;
      }
      while((low<=high)&&(location==-1));
      return location;
      }
      private static String remainingElements(int[] arr,int low,int high){
        StringBuilder temporary=new  StringBuilder();
        for(int i=0;i<low;i++)
            temporary.append(" ");
            for(int i=low;i<=high;i++)
             temporary.append(arr[i]+" ");
             return String.format("%s%n",temporary);
        }
        public static void main(String[] args){
            Scanner read=new Scanner(System.in);
            SecureRandom generator=new SecureRandom();
            int[] arr=new int[15];
            for(int i=0;i<arr.length;i++)
                arr[i]=10+generator.nextInt();
            Arrays.sort(arr);
            System.out.printf("%s%n%n",Arrays.toString(arr));
            System.out.print("Please,Enter an Integer value(-1 to quit):");
            int searchInt=read.nextInt();
            while(searchInt!=1){
                int location=binarysearch(arr,searchInt);
                if(location==-1)
                {
                    System.out.printf("%d is not found%n%n",searchInt);
                }
                else{
                    System.out.printf("%d is found in the position %d%n%n",searchInt,location);
                }
                System.out.print("Please,Enter an Integer value(-1 to quit):");
                searchInt=read.nextInt();   
            }
        }
      }


    
