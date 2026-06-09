import java.util.Scanner;

public class FibonacciTermsCalculation {// Time Calculation:O(2^n) or O(1.618).
    public static void FibonacciCalculation(int a, int b, int n) {
        if (n == 0) {
            return;
        }
        int c = a + b;
        System.out.print(c + " ");
        FibonacciCalculation(b, c, n - 1);

    }

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        System.out.println("\n \t \t \t \t \tProgram to Print the Fibonacci Terms using Recursion:...");
        System.out.println("\n \t \t \t \t \t=========================================================");
        System.out.println("\n \t \t \t \t \tEnter the value of n:...");
        int n = read.nextInt();
        int a = 0, b = 1;
        System.out.print(a + " " + b + " ");
        FibonacciCalculation(a, b, n - 2);

    }
}