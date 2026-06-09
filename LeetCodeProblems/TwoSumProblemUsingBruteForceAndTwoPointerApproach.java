import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;

public class TwoSumProblemUsingBruteForceAndTwoPointerApproach {
    // @SuppressWarnings("null")
    private static ArrayList<Integer> TwoSumProblemUsingBruteForceApproach(int[] arr, int target) {
        ArrayList<Integer> vec = new ArrayList<>();
        if (arr.length == 0) {
            System.out.println("\n \t \t \t \t \t \t \t Warning:Array is empty:...");
            return vec;
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    vec.add(i);
                    vec.add(j);
                    return vec;
                }
            }
        }
        vec.add(-1);
        return vec;
    }

    private static int[] TwoSumProblemUsingTwoPointerApproach(int[] arr, int target) {
        int st = 0;
        int end = arr.length - 1;
        Arrays.sort(arr);
        while (st < end) {
            if (arr[st] + arr[end] == target) {
                return new int[] { st, end };
            } else if (arr[st] + arr[end] > target) {
                end--;
            } else {
                st++;
            }
        }
        return new int[] { -1 };

    }

    // function that takes element of array as input from the user:
    private static void InputArr(int arr[], int size, int i) {
        Scanner input = new Scanner(System.in);
        if (i >= size) {
            return;
        }
        arr[i] = input.nextInt();
        InputArr(arr, size, ++i);
    }

    // function that print the individual elements of array with a space.
    private static void PrintArr(int arr[], int size, int i) {
        if (i >= size) {
            return;
        }
        System.out.print(arr[i] + " ");
        PrintArr(arr, size, ++i);
    }

    public static void main(String[] args) {
        System.out.println(
                "\n \t \t \t \t \t \t \t Program to find the desired target value in an Array using TwoSumProblemUsingBruteForceAndTwoPointerApproach");
        System.out.println(
                "\n \t \t \t \t \t \t \t==============================================================================================================");
        try (Scanner read = new Scanner(System.in)) {
            int i = 0, target;
            System.out.println("\n \t \t \t \t \t \t \t \t \t Enter the size of Array:...");
            int size = read.nextInt(); // declare the size of array:
            System.out.println("\n \t \t \t \t \t \t \t \t \t Enter your desired target value:...");
            target = read.nextInt();
            int arr[] = new int[size];// declare and create an array:
            System.out
                    .println("\n \t \t \t \t \t \t \t \t \t Enter the elements in an Array according to its size:...");
            InputArr(arr, arr.length, i);
            System.out.println("\n \t \t \t \t \t \t \t \t \t The Output the elements of Array are:...");
            PrintArr(arr, arr.length, i);
            ArrayList<Integer> items = TwoSumProblemUsingBruteForceApproach(arr, target);
            System.out.println(
                    "\n \t \t \t \t \t \t \t \t \t Now,to determine the Two Sum Problem using Brute Force Approach is:... ");
            System.out.println(
                    "\n \t \t \t \t \t \t \t \t \t The indices at which the sum of the two elements of array is equal to my target value is:...");
            for (int idx : items) {// using ehanced for loop (for each loop) to walk through array:
                System.out.println(idx + " ");
            }
            int[] num = TwoSumProblemUsingTwoPointerApproach(arr, target);
            System.out.println(
                    "\n \t \t \t \t \t \t \t \t \t Now, to determine the Two Sum Problem using Two Pointers Approach is:...");
            System.out.println(
                    "\n \t \t \t \t \t \t \t \t \t The indices at which the sum of the two elements of array is equal to my target value is:...");
            for (int idx : num) {// using ehanced for loop (for each loop) to walk through array:
                System.out.println(idx + " ");
            }
        }

    }
}