import java.util.Scanner;
public class FindGCDUsingRecursion {
  public static int gcd(int x, int y) {
    if (y == 0)
      return x;
    return gcd(y, x % y);
  }

  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    System.out
        .println("\n \t \t \t \t \t \t Program to Calculate the Greatest Common Divisor(GCD) Using Recursion:...");
    System.out
        .println("\n \t \t \t \t \t \t============================================================================");
    System.out.println("\n \t \t \t \t \t \t Enter the value of x and y:...");
    int x = scan.nextInt();
    int y = scan.nextInt();
    int gcd = gcd(x, y);
    System.out.println("Greatest(Highest) Common Divisor is "+ gcd);
  }
}