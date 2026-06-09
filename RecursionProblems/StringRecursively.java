import java.util.Scanner;

public class StringRecursively {
    static Scanner read = new Scanner(System.in);
    public static void StringReverse(char[] arr, int size) {
        if (size == 0)
            return;
        System.out.println(arr[size - 1] + " ");
        StringReverse(arr, size - 1);// Recursive step:
    }

    // Take the Elements of Array as Inputted from the User:
    public static void InputArr(char[] arr, int size, int i) {
        if (i >= size)
            return;
        arr[i] = read.next().charAt(0);
        InputArr(arr, size, ++i);
    }

    // Output the Inputted Array:
    public static void printArr(char[] arr, int size, int i) {
        if (i >= size)
            return;
        System.out.print(arr[i] + " ");
        printArr(arr, size, ++i);
    }

    public static void main(String[] args) {
        System.out.println("\n \t \t \t \t \t \tProgram to print the String Backward Recursively:...");
        System.out.println("\n \t \t \t \t \t \t=====================================================");
        int size;
        System.out.println("\n \t \t \t \t \t Enter the size of character array:...");
        size = read.nextInt();
        int i = 0;
        char[] arr = new char[size];
        // take the Elements of array as inputted from the user:
        InputArr(arr, size, i);
        printArr(arr, size, i);
        StringReverse(arr, size);
    }
}