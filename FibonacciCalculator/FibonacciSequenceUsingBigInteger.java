// package codewithabdul;
import java.util.Scanner;
import java.math.BigInteger;
public class FibonacciSequenceUsingBigInteger{
    private static BigInteger TWO=BigInteger.valueOf(2);
    public static BigInteger FibonacciTermsCalculation(BigInteger n){
        if(n.equals(BigInteger.ZERO)||n.equals(BigInteger.ONE)){
            return n;
        }
        return FibonacciTermsCalculation(n.subtract(BigInteger.ONE)).add(FibonacciTermsCalculation(n.subtract(TWO)));
    }
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.println("\n \t \t \t \t \t Program to Calculate the Fibonacci terms using BigInteger:...");
        System.out.println("\n \t \t \t \t \t===============================================================");
        System.out.println("\n \t \t \t \t \tEnter the value of x:...");
        int x=input.nextInt();
        for(int i=0;i<=x;i++){
            System.out.printf("Fibonacci of %d is:%d%n",i,FibonacciTermsCalculation(BigInteger.valueOf(i)));
        }

    }
}