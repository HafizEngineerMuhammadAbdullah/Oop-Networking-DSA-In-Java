// package codewithabdul;

import java.util.Scanner;

// Program to Calculate the Factorial:
public class FactorialCalculator {
    public static long factorial(long n) {
        if (n < 0 || n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        // Prompts the User:
        System.out.println("\n \t \t \t \t \tProgram to make the Factorial Calculator:...");
        System.out.println("\n \t \t \t \t \tTill  Where do you want to print the table:...");
        System.out.println("\n \t \t \t \t \t====================================================");
        long counter = read.nextInt();
        System.out.println("\n Factorial");
        // Calculate the Factorial:
        for (int i = 0; i <= counter; i++) {
            System.out.printf("%d! = %d%n", i, factorial(i));
        }

    }
}