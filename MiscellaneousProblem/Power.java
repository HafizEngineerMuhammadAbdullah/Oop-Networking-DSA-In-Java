import java.util.Scanner;

public class Power {
    public static int BaseExp(int base, int exp) {
        if (exp > 0) {
            if (exp == 1) {
                return base;
            }
            return base * BaseExp(base, exp - 1);
        } else if (exp == 0) {
            return 1;
        } else {
            return (1 / base) * BaseExp(base, exp + 1);
        }
    }

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        System.out.println("\n \t \t \t \t \t Program to find the power of a base:...");
        System.out.println("\n \t \t \t \t \t======================================");
        System.out.println("\n \t \t \t \t \t Enter the value of base:...");
        int base = read.nextInt();
        System.out.println("\n \t \t \t \t \t Enter the value of exponent:...");
        int exp = read.nextInt();
        System.out.println(BaseExp(base, exp));

    }
}