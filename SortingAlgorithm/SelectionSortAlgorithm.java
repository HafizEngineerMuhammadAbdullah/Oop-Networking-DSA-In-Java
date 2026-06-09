import java.util.*;

public class SelectionSortAlgorithm {
    public static Scanner read = new Scanner(System.in);

    // method that takes the element of array as input from the user.
    public static void inputArr(int[] arr, int k) {
        if (k >= arr.length) {
            return;
        }
        arr[k] = read.nextInt();
        inputArr(arr, ++k);
    }

    // prints the element of array.
    public static void printArray(int[] arr, int k) {
        if (k >= arr.length) {
            return;
        }
        System.out.print(arr[k] + " ");
        printArray(arr, ++k);
    }

    // method that perform selection sort algorithm
    public static void selectionSortAlgorithmVersion1(int arr1[]) {// TimeComplexity(TC):O(n^2)
        // control the iteration(outer loop)
        for (int i = 0; i < arr1.length - 1; ++i) {
            // smallest element push towards the left side of the array.
            for (int j = i + 1; j < arr1.length; ++j) {
                if (arr1[i] > arr1[j]) {
                    int temp = arr1[i];
                    arr1[i] = arr1[j];
                    arr1[j] = temp;
                }
            }
        }
    }

    // method that perform selection sort algorithm
    public static void selectionSortAlgorithmVersion2(int arr2[]) {
        // control the outer loop iteration.
        for (int i = 0; i < arr2.length - 1; ++i) {// Time Complexity=>TC:O(n)
            int smallestIdx = i;
            // push the smallest element towards the left.
            for (int j = i + 1; j < arr2.length; ++j) {
                if (arr2[j] < arr2[smallestIdx]) {
                    smallestIdx = j;
                }
            }
            int temp = arr2[i];
            arr2[i] = arr2[smallestIdx];
            arr2[smallestIdx] = temp;

        }
    }

    public static void main(String[] args) {
        System.out.println("\n \t \t \t \t \t \t \t \t  Program to Implement the Selection Sort Algorithm:...");
        System.out.println("\n \t \t \t \t \t \t \t \t=========================================================");
        int k = 0;
        System.out.println("\n \t \t \t \t \t \t \t \t \t Enter the size of Array1:...");
        int size = read.nextInt();// declare the size of array
        int arr1[] = new int[size];// declare and create an array.
        // take the elements of Array as input from the user.
        System.out.println("\n \t \t \t \t \t \t \t \t \t Enter the Elements in an Array1:...");
        inputArr(arr1, k);
        // print the elements of array.
        System.out.println("\n \t \t \t \t \t \t \t \t \t Output the Elements of Array1:...");
        printArray(arr1, k);
        selectionSortAlgorithmVersion1(arr1);// call the selection sort algorithm version1 to sort the given array in an
                                             // ascending order.
        System.out.println(
                "\n \t \t \t \t \t \t \t \t The resulting sorted Array after applying Selection Sort Algorithm Version1 are:...");
        printArray(arr1, k);
        System.out.println("\n \t \t \t \t \t \t \t \t \t Enter again the size of Array2:...");
        size = read.nextInt();// declare the size of array
        int arr2[] = new int[size];// declare and create an array.
        // take the elements of Array as input from the user.
        System.out.println("\n \t \t \t \t \t \t \t \t \t Enter again the Elements in an Array2:...");
        inputArr(arr2, k);
        // print the elements of array.
        System.out.println("\n \t \t \t \t \t \t \t \t \t Output the Elements of Array2:...");
        printArray(arr2, k);
        selectionSortAlgorithmVersion2(arr2);// call the selection sort algorithm version2 to sort the given array in an
                                             // ascending order.
        System.out.println(
                "\n \t \t \t \t \t \t \t \t The resulting sorted Array after applying Selection Sort Algorithm Version2 are:...");
        printArray(arr2, k);
    }
}
