// package codewithabdul;
import java.math.BigInteger;
import java.util.Scanner;
// Program to Calculate the Factorial:
public class FactorialCalculatorUsingBigInteger{
    public static BigInteger factorial(BigInteger n){
        if(n.compareTo(BigInteger.ONE)<=0){
            return BigInteger.ONE;
        }
        else
        return n.multiply(factorial(n.subtract(BigInteger.ONE)));
    }
        public static void main(String[] args){
        Scanner read=new Scanner(System.in);
        //Prompts the User:
        System.out.println("\n \t \t \t \t \tProgram to make the Factorial Calculator:...");
        System.out.println("\n \t \t \t \t \tTill  Where do you want to print the table:...");
        System.out.println("\n \t \t \t \t \t====================================================");
        long counter=read.nextInt(); 
        System.out.println("\n Factorial");
        //Calculate the Factorial:
        for(int i=0;i<=counter;i++)
        {
            System.out.printf("%d!=%d%n",i,factorial(BigInteger.valueOf(i)));
        }

    }
}