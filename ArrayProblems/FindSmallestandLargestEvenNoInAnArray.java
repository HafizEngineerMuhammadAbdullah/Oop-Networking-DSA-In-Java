import java.util.Scanner;
import java.util.ArrayList;

public class FindSmallestandLargestEvenNoInAnArray {

   public static void InputArr(int arr[], int n, int k) {// recursive function that gets (retrieve) user input.
      Scanner input = new Scanner(System.in);
      if (k >= n) {
         System.out.println();
         return;
      }
      arr[k] = input.nextInt();
      InputArr(arr, n, ++k);
   }

   public static void PrintArr(int arr[], int n, int k) {// recursive function that print the elements of Array.
      if (k >= n) {
         System.out.println();
         return;
      }
      System.out.print(arr[k] + " ");
      PrintArr(arr, n, ++k);
   }

   public static void main(String[] args) {
      System.out.println("\n \t \t \t \t \t \t Program to find the Smallest and Largest Even Number In An Array:...");
      System.out.println("\n \t \t \t \t \t \t=====================================================================");
      Scanner read = new Scanner(System.in);
      int k = 0, j = 0;
      System.out.println("\n \t \t \t \t \t \t \t Enter the size of array:...");
      int n = read.nextInt();
      // declare and create an array:
      int[] arr = new int[n];// array1
      ArrayList<Integer> vec = new ArrayList<>();// array2
      System.out.println("\n \t \t \t \t \t \t \t Enter the elements in an array of size " + n + ":");
      InputArr(arr, n, k);
      System.out.println("\n \t \t \t \t \t \t \t Output of the elements of array are:...");
      PrintArr(arr, n, k);
      // process an element and find the even no in an array and store it in another
      // array(say array2):
      for (int i = 0; i < n; i++) {
         if (arr[i] % 2 == 0) {
            vec.add(arr[i]);
         }
      }
      System.out.println("\n \t \t \t \t \t \t \t Output of the elements of array2 (Even Array) are:...");
      for (int item : vec) {// using enhanced for loop.
         System.out.printf("%d ", item);
      }
      long Smallest = 905657l;
      long Largest = -938886l;
      // process an element and find the smallest and largest even no in an
      // array2(arraylist):
      for (int i = 0; i < vec.size(); i++) {
         if (vec.get(i) < Smallest) {
            Smallest = vec.get(i);
         }
         if (vec.get(i) > Largest) {
            Largest = vec.get(i);
         }
      }
      System.out.println("\n \t \t \t \t \t \t \t The Smallest Even Number in an Array is: " + Smallest);
      System.out.println("\n \t \t \t \t \t \t \t The Largest Even Number in an Array is: " + Largest);
   }
}