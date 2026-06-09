// import java.util.Scanner;
// //Program to find the product of array except self
// public class ProductOfArrayExceptSelfUsingBruteForceApproach{

//       Scanner scan = new Scanner(System.in);
//      public static void ProductOfArrayExceptSelf(int[] arr,int n){
//              int product = 1;
//              for(int i=0;i<n;i++){//process the product.
//                 product *= arr[i]; 
//              }
//              for(int i=0;i<n;i++){//find the product except self and assign it to that position(location) of array.
//                 arr[i] = product / arr[i];
//              }
//              return;
//      }
//      public static void InputArr(int arr[],int n,int i){//recursive function that gets (retrieve) user input.
//         Scanner input = new Scanner(System.in);
//         if(i>=n){
//             return;
//         }
//         arr[i] = input.nextInt();
//         InputArr(arr,n,++i);
//      }
//      public static void OutputArr(int arr[],int n,int i){//recursive function that returns output.
//         if(i>=n){
//             return;
//         }
//         System.out.print(arr[i]+" ");
//         OutputArr(arr,n,++i);
//      }
//     public static void main(String[] args){
//             System.out.println("\n \t \t \t \t \t \t Program to find the product of array except self:...");
//             System.out.println("\n \t \t \t \t \t \t=====================================================");
//             int i = 0;
//             //declare and create and array.
//             final int n = 4;//n=>arraysize.
//             int arr[] = new int [n];
//             //take the elements of array as input from the user.
//             System.out.println("\n \t \t \t \t \t \t \t Enter the elements in an array:...");
//             InputArr(arr,n,i);
//             ProductOfArrayExceptSelf(arr,n);
//             System.out.println("\n \t \t \t \t \t \t \t The Product of array except self is:...");
//             OutputArr(arr,n,i);
//     }
// }
import java.util.Scanner;

//Program to find the product of array except self
public class ProductOfArrayExceptSelfUsingBruteForceApproach {

   Scanner scan = new Scanner(System.in);

   public static void ProductOfArrayExceptSelf(int[] arr, int n) {
      int[] item = new int[n];// create and declare an empty array.
      for (int i = 0; i < n; i++) {// process the product.
         int product = 1;
         for (int j = 0; j < n; j++) {
            if (i != j) {
               product *= arr[j];
            }
         }
         item[i] = product;// find the product except self and assign it to that position(location) of
                           // array.
      }
      // print the item array.
      for (int list : item) {
         System.out.print(list + " ");
      }
      return;
   }

   public static void InputArr(int arr[], int n, int i) {// recursive function that gets (retrieve) user input.
      Scanner input = new Scanner(System.in);
      if (i >= n) {
         return;
      }
      arr[i] = input.nextInt();
      InputArr(arr, n, ++i);
   }

   public static void OutputArr(int arr[], int n, int i) {// recursive function that returns output.
      if (i >= n) {
         return;
      }
      System.out.print(arr[i] + " ");
      OutputArr(arr, n, ++i);
   }

   public static void main(String[] args) {
      System.out.println(
            "\n \t \t \t \t \t \t Program to find the product of array except self using Brute Force Approach:...");
      System.out.println(
            "\n \t \t \t \t \t \t=================================================================================");
      int i = 0;
      // declare and create and array.
      final int n = 4;// n=>arraysize.
      int arr[] = new int[n];
      // take the elements of array as input from the user.
      System.out.println("\n \t \t \t \t \t \t \t Enter the elements in an array:...");
      InputArr(arr, n, i);
      System.out.println("\n \t \t \t \t \t \t \t The Product of array except self is:...");
      ProductOfArrayExceptSelf(arr, n);
      //OutputArr(arr, n, i);
   }
}