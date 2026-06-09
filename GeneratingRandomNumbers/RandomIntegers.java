
//import the class SecureRandom from the "java.security" package. 
import java.security.SecureRandom;
import java.util.Scanner;

public class RandomIntegers {
    public static void main(String[] args) {
        System.out.println(
                "\n \t \t \t \t \t \t \t  Program to generate a random integer 'n times' from the range of 1-6");
        System.out.println(
                "\n \t \t \t \t \t \t \t=========================================================================");
        // object of class Scanner take input from the keyboard typed by the user.
        Scanner scan = new Scanner(System.in);
        System.out.println("\n \t \t \t \t \t \t \t \t How many random integers(numbers) do you want to produce:...");
        int n = scan.nextInt();// declare and take the value of n from the user.
        // create an object of class Secure Random that generate secure random numbers.
        SecureRandom randomNo = new SecureRandom();
        // loop n times
        for (int i = 1; i <= n; ++i) {
            // pick a random integer from 1-6
            int face = 1 + randomNo.nextInt(6);
            System.out.printf("%d ", face);// display generated random integer.
            // print a new line when 5 random numbers in each line has produced.
            if (i % 5 == 0) {
                System.out.println();
            }
        }
    }
}
