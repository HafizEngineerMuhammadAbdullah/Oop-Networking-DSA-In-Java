public class ReverseNumberUsingLoop{
    public static void main(String[] args){
        System.out.println("\n \t \t \t \t \t \t \t Program to Reverse a number(Integer) using loop:...");
        System.out.println("\n \t \t \t \t \t \t \t=====================================================");
        java.util.Scanner scan=new java.util.Scanner(System.in);
        //take the integer as input from the user:
        System.out.println("\n \t \t \t \t \t \t \t \t Input any Integer(combination of numbers):...");
        int N=scan.nextInt();
        String newString="";
        //code to reverse the integer using remainder(modulus) and division operator: 
        while(N!=0){
        int lastdig=N%10;
        newString+=lastdig;
        N=N/10;
        }
        System.out.printf("%n \t \t \t \t \t \t \t \tThe reverse integer of the original integer will be:%n \t \t \t \t \t \t \t \t \t%s%n",newString);


    }
}