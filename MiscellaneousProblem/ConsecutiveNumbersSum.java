import java.util.Scanner;
public class ConsecutiveNumbersSum{
    public static int SumofConsecutiveNumbers(int n,int sum){
        if(n==0)
        {
            return sum;
        }
         sum+=n;
        return SumofConsecutiveNumbers(n-1,sum);
    }
    public static void main(String[] args)
    {
       System.out.println("\n \t \t \t \tProgram to find the ConsecutiveNumbersSum of a given number:...");
       System.out.println("\n \t \t \t \t================================================================");
       Scanner read=new Scanner(System.in);
       System.out.println("\n \t \t \t \t \t \t Enter any number:...");
       System.out.println("\n \t \t \t \t \t \t=======================");
       int n=read.nextInt();
       int sum=0;
       System.out.println(SumofConsecutiveNumbers(n,sum));

    }
}