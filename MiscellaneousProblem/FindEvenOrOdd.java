import java.util.NoSuchElementException;
import java.util.Scanner;

import javax.print.attribute.IntegerSyntax;

public class FindEvenOrOdd {
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println(
                "\n \t \t \t \t \t \t \t \t \tProgram to check whether the inputted number is Even Or Odd:...");
        System.out.println(
                "\n \t \t \t \t \t \t \t \t====================================================================");
        // declare a local variable called 'n'.
        int n = 0;
        try {
            // prompts the user to give the Integer number(value).
            System.out.println("Please,Enter an Integer value(number)");
            n = scan.nextInt();
        } catch (NoSuchElementException e) {
            System.out.println("Invalid Integer");
            return; // ❗ Stop program here
        }
        // declare and initialize the reference of String type object array
        String[] arr = { "Even", "Odd" };
        System.out.println(arr[n % 2]);
        Integer.parseInt(null)
    }
}
