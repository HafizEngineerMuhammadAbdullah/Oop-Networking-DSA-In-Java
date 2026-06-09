//Program to convert the integer numbers into English Alphabetic words

import java.util.Scanner;
//digit.charAt(idx);=> it returns the ASCII code(value).
public class ConvertToAlphabeticNumbers {
    static Scanner read = new Scanner(System.in);
    // declare and initialize the reference of String type Object Array.
    static String arr[] = { "Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine" };

    // method that convert the Integers into English Alphabetic Words using Iteration
    public static void covertToEnglishAlphabeticWordsUsingIteration(String str) {
        // String digit = Integer.toString(n);//converts the Integer value into String
        System.out.println("\n \t \t \t \t \t \t \t \t \t covert To English Alphabetic Words Using Iteration  : ");
        for (int idx = 0; idx < str.length(); ++idx) {
            int N = str.charAt(idx) - '0';
            System.out.print(arr[N] + " ");
        }
        return;
    }
    //method that convert the Integers into English Alphabetic words using Recursion
    public static void covertToEnglishAlphabeticWordsUsingRecursion(String str,int idx){
        if(idx == str.length()){
            return;
        }
            int digit = str.charAt(idx++) - '0';
            System.out.print(arr[digit] + " ");
            covertToEnglishAlphabeticWordsUsingRecursion(str, idx);

    }

    public static void main(String[] args) {
        System.out.println(
                "\n \t \t \t \t \t \t \t \t \t Program to convert the Integer Numbers into English Alphabetic Words:...");
        System.out.println(
                "\n \t \t \t \t \t \t \t \t \t=============================================================================");
        // prompts the user to give the Integer Numbers.
        System.out.println("\n \t \t \t \t \t \t \t \t \t \t Enter an Integer Numbers:...");
        String str = read.nextLine();
        covertToEnglishAlphabeticWordsUsingIteration(str);
        System.out.println("\n \t \t \t \t \t \t \t \t \t \t \t covert To English Alphabetic Words Using Recursion : ");
        covertToEnglishAlphabeticWordsUsingRecursion(str, 0);

    }
}
