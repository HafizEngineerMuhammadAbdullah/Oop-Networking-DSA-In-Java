import java.util.Arrays;

public class BinarySearchUsingRecursion {

  // function that performs binarySearch algorithm using recursion,
  public static int recBinarySearch(int arr[], int tar, int st, int end) {
    if (st <= end) {
      int mid = st + (end - st) / 2;
      if (tar < arr[mid]) { // search in the first half.
        return recBinarySearch(arr, tar, st, mid - 1);
      } else if (tar > arr[mid]) { // search in the second half.
        return recBinarySearch(arr, tar, mid + 1, end);
      } else { // if target and array of mid matches then4 return mid index.
        return mid;
      }
    }
    return -1;

  }

  public static void main(String... args) {
    System.out.println("\n \t \t \t \t \t \t Program to Implement the Binary Search Algorithm Using Recursion:...");
    System.out.println("\n \t \t \t \t \t \t======================================================================");
    java.util.Scanner read = new java.util.Scanner(System.in);// fully qualified class name.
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
    System.out.println("\n \t \t \t \t \t \t Output the elements of array in a sorted order(ascending order).");
    for (int i = 0; i < arr.length; i++) {
      System.out.print(arr[i] + " ");
    }
    System.out.println("\n \t \t \t \t \t \t \t Enter your target value:...");
    int tar = read.nextInt();
    int result = recBinarySearch(arr, tar, 0, arr.length - 1);
    if (result != -1) {
      System.out.println("\n \t \t \t \t \t \t \t Your target value is found at index: " + result);
    } else {
      System.out.println("\n \t \t \t \t \t \t \t Your target value is not found in the given array "+result);
    }
  }
}