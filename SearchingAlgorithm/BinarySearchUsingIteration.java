import java.util.Arrays;

public class BinarySearchUsingIteration {

    // function that performs binarySearch algorithm.
    public static int binarySearch(int[] arr, int tar) {// iterative code
        int st = 0, end = arr.length - 1;
        while (st <= end) {
            int mid = st + (end - st) / 2;
            if (tar < arr[mid]) {
                end = mid - 1; // search in first(1st) half of the array.
            } else if (tar > arr[mid]) {
                st = mid + 1; // search in second(2nd) half of the array.
            } else // if array of mid and target matches then return mid index.
                return mid;
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(
                "\n \t \t \t \t \t \t Program to Implement the Binary Search Algorithm Using Iteration(loop):...");
        System.out
                .println("\n \t \t \t \t \t \t======================================================================");
        java.util.Scanner read = new java.util.Scanner(System.in);// fully qualified class name
        System.out.println("\n \t \t \t \t \t \t \t Enter the value of size of array:...");
        int size = read.nextInt();
        int[] arr = new int[size];
        // take the elements in an array as input from the user.
        System.out.println("\n \t \t \t \t \t \t \t Enter the elements in an array:...");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = read.nextInt();
        }
        Arrays.sort(arr);
        // Output the elements of array in a sorted order(ascending).
        System.out.println("\n \t \t \t \t \t \t Output the elements of array in a sorted order(ascending order):...");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        //prompt for taking target value
        System.out.println("\n \t \t \t \t \t \t \t Enter your target value:...");
        int tar = read.nextInt();
        int result = binarySearch(arr, tar);
        if(result != -1){
            System.out.println("\n \t \t \t \t \t \t \t Your target value is found at index: "+result);
        } else{
            System.out.println("\n \t \t \t \t \t \t \t Your target value is not found in the given array "+result);
        }
    }
}