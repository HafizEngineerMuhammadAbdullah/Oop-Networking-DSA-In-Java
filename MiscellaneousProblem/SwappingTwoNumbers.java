import java.util.Scanner;
public class SwappingTwoNumbers {
    public static void swapFunction(int x,int y){
        //swapping code
        x = x + y;
        y = x - y;
        x = x - y;
        //print swapped  integers/whole numbers 
        System.out.println("\n \t \t \t \t \t \t \t \t The two numbers after swapping are: ");
        System.out.println("\n \t \t \t \t \t \t \t \t a = "+x);
        System.out.println("\n \t \t \t \t \t \t \t \t b = "+y);        
        return;
    }
    public static void main(String[] args) {
        System.out.println("\n \t \t \t \t \t \t \t \t Program to Swap(interchange) two numbers:...");
        System.out.println("\n \t \t \t \t \t \t \t \t====================================================");
        //create an object of class Scanner.
        Scanner read = new Scanner(System.in); 
        //declare two variables.
        int a,b;
        System.out.println("\n \t \t \t \t \t \t \t \t Enter any two Integers or whole numbers");
        a = read.nextInt();
        b = read.nextInt();
        System.out.println("\n \t \t \t \t \t \t \t \t The two numbers before swapping are:");
        System.out.println("\n \t \t \t \t \t \t \t \t a = "+a);
        System.out.println("\n \t \t \t \t \t \t \t \t b = "+b);
        swapFunction(a,b);
        System.out.println(Math.sqrt(900.0));
    }
}
