import java.util.*;
public class BubbleSortAlgorithm {
    public static Scanner read = new Scanner(System.in);
    //method that takes the element of array as input from the user.
    public static void inputArr(int[] arr,int k){
        if(k >= arr.length){
            return;
        }
        arr[k] = read.nextInt();
        inputArr(arr, ++k);
    }
    //prints the elements of array.
    public static void printArray(int[] arr,int k){
        if(k >= arr.length){
            return;
        }
        System.out.print(arr[k]+" ");
        printArray(arr, ++k);
    }
    //method that performs bubble sort algorithm
    public static void bubbleSortAlgorithm(int arr[]){//TimeComplexity(TC):O(n^2)
        //control the iteration.
        for(int i=0; i<arr.length-1; ++i){
            boolean isSwap = false;//optimization.
            //control the adjacent element comparison
            for(int j=0; j<arr.length-i-1; ++j){//push the largest element towards the last(right) of array.
               if(arr[j] > arr[j+1]){
                    swap(arr,j,j+1);
                    isSwap = true;
               }
            }

            if(!isSwap){//array is already sorted.
                return;
            }
        }
    }
    private static void swap(int arr[],int x,int y){
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
        return;
    }

    public static void main(String[] args) {
        System.out.println("\n \t \t \t \t \t \t \t \t  Program to Implement the Bubble Sort Algorithm:...");
        System.out.println("\n \t \t \t \t \t \t \t \t=========================================================");
        int k = 0;
        System.out.println("\n \t \t \t \t \t \t \t \t \t Enter the size of Array:...");
        int size = read.nextInt();//declare the size of array
        int arr[] = new int[size];//declare and create an array.
        //take the elements of Array as input from the user.
        System.out.println("\n \t \t \t \t \t \t \t \t \t Enter the Elements in an Array:...");
        inputArr(arr, k);
        //print the elements of array.
        System.out.println("\n \t \t \t \t \t \t \t \t \t Output the Elements of Array:...");
        printArray(arr, k);
        bubbleSortAlgorithm(arr);//call the bubble sort algorithm to sort the given array in an ascending order.
        System.out.println("\n \t \t \t \t \t \t \t \t The resulting sorted Array after applying Bubble Sort Algorithm are:...");
        printArray(arr, k);
    }
}
