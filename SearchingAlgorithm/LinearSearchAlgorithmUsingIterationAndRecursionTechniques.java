import java.util.Scanner;
public class LinearSearchAlgorithmUsingIterationAndRecursionTechniques {
    static Scanner input = new Scanner(System.in);

    // method that perform(implement) the linear search algorithm using an
    // Iteration(loop) technique.
    public static void linearSearchAlgorithmUsingIterationTechnique(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.println(
                        "\n \t \t \t \t \t \t \t Your desired target value is found at location(position) " + i
                                + " using Iteration technique");
                return;
            }
        }
        System.out.println("\n \t \t \t \t \t \t \t  Your desired value isn't found in the Array");
        return;
    }

    // method that perform(implement) the linear search algorithm using Recursion
    // technique.
    private static void linearSearchAlgorithmUsingRecursionTechnique(int arr[], int target, int i) {
        if (i >= arr.length) {
            return;
        }
        if (arr[i] == target) {
            System.out.println(
                    "\n \t \t \t \t \t \t \t Your desired target value is found at location(position) " + i
                            + " using Recursion technique");
            return;
        }
        linearSearchAlgorithmUsingRecursionTechnique(arr, target, ++i);

    }

    // Recursive method that takes the elements of array as input from the user
    private static void inputArr(int[] arr, int i) {
        if (i >= arr.length) {
            return;
        }
        arr[i] = input.nextInt();
        inputArr(arr, ++i);
    }

    // Output the inputted array recursively
    private static void outputArr(int[] arr, int i) {
        if (i >= arr.length) {
            return;
        }
        System.out.print(arr[i] + " ");
        outputArr(arr, ++i);
    }

    public static void main(String[] args) {
        System.out.println(
                "\n \t \t \t \t  Program to Implement Linear Search Algorithm Using Iteration(Loops) and Recursion Techniques:...");
        System.out.println(
                "\n \t \t \t \t====================================================================================================");
        int i = 0, target;

        final int size = 6;// declare and initialize the size of array.

        int[] arr = new int[size];// declare and create an array

        // take the elements of array as input from the user:
        System.out.println("\n \t \t \t \t \t \t \t \t Enter the Elements in an Array:");
        inputArr(arr, i);
        // Output the elements of Inputted array.
        System.out.println("\n \t \t \t \t \t \t \t \t Output of elements of Array are:");
        outputArr(arr, i);
        while (true) {
            System.out.println("\nWhich Actions do you want to Choose:");

            System.out.println(
                    "\n1.Find your desired target value using Iteration(loop) technique of Time Complexity O(n)");

            System.out.println("\n2.Find your desired target value using Recursion technique of Time Complexity O(n)");

            System.out.println("\n3.Exit from the Program");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n \t \t \t \t \t \t \t \t Input your desired target value:...");
                    target = input.nextInt();
                    linearSearchAlgorithmUsingIterationTechnique(arr, target);
                    break;
                case 2:
                    System.out.println("\n \t \t \t \t \t \t \t \t Input your desired target value:...");
                    target = input.nextInt();
                    linearSearchAlgorithmUsingRecursionTechnique(arr, target, i);
                    break;
                case 3:
                System.out.println("\nExiting from the Program...GoodBye!");
                    return;//clean exit from main.
                default:
                    System.out.println("\n \t \t \t \t \t \t \t \t \t Invalid input!");
                    System.out.println("Would you like to continue taking input Yes or No(Y/N)");
                    input.nextLine(); // consume leftover newline
                    String choose = input.nextLine();
                    if (choose.equalsIgnoreCase("N")) {
                        System.out.println("\nExiting from the Program...GoodBye!");
                        return;
                    }
            }
        }
    }
}
