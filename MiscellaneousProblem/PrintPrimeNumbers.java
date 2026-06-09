500public class PrintPrimeNumbers{
    //function that check whether the number is prime or not. 
    public static boolean IsPrime(int N){
        if(N<=1){
          return false;
        }
        for(int i=2;i<N;i++){
            if(N%i==0){
                return false;
            }
        }
        return true;
    }
    //function that print the prime numbers till n.
    public static void PrintPrime(int n,int i){
        if(i==n+1){
            return;
        }
        if(IsPrime(i)==true){
             System.out.printf("%d ",i);
             PrintPrime(n,++i);
        }
        else{
            PrintPrime(n,++i);
        }
        
    }
  public static void main(String[] args){
        System.out.println("\n \t \t \t \t \t \t Program to print the Prime Numbers from 1 till nth term:...");
        System.out.println("\n \t \t \t \t \t \t===========================================================");
        java.util.Scanner scan=new java.util.Scanner(System.in);
        //take the value of 'n' as input from the user.
        System.out.println("\n \t \t \t \t \t \t \t Enter the value of n:...");
        int n=scan.nextInt();
        System.out.println("\n \t \t \t \t \t \t \t The Prime Numbers from 1 till nth term are:...");
        int i=1;
        PrintPrime(n,i);
  }
}