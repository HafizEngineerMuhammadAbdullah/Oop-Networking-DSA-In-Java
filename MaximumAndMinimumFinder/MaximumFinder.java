import java.util.Scanner;

//Program to find the Maximum number among the three given numbers. 
public class MaximumFinder {
    public static void main(String[] args) {
        System.out.println(
                "\n \t \t \t \t \t \t \t \t Program to find the Maximum number among the three given numbers:...");
        System.out.println(
                "\n \t \t \t \t \t \t \t \t=======================================================================");
        Scanner input = new Scanner(System.in);
        // prompt for and take three numbers as input from the user.
        System.out.println(
                "\n \t \t \t \t \t \t \t Enter any three floating-point values or integer numbers separated by spaces:...");
        double x = input.nextDouble();
        double y = input.nextDouble();
        double z = input.nextDouble();
        // assign the maximum value to another local variable.
        double result = findMaximum(x, y, z);//call the method to find the maximum
        // assign the maximum value came from the
        // findMaximumUsingMathClassStaticMethodMax method to another local variable.
        double max = findMaximumUsingMathClassStaticMethodMax(x, y, z);
        // display the maximum value.
        System.out
                .println("\n \t \t \t \t \t \t \t \t \t The Maximum value among the three given numbers is: " + result);
        System.out
                .println("\n \t \t \t \t \t \t \t \t \t The Maximum value among the three given numbers is: " + max);

    }

    // determine the maximum value through/using the function.
    public static double findMaximum(double a, double b, double c) {
        double maxValue = c;// assume 'c' is the largest value.
        // determine whether b is greater than maximum value, if so assign it to a
        // maximum variable.
        if (b > maxValue) {
            maxValue = b;
        }
        // determine whether a is greater than maximum value, if so assign it to a
        // maximum variable.
        if (a > maxValue) {
            maxValue = a;
        }
        return maxValue;
    }

    // function that determine the maximumvalue among three numbers using class Math
    // static method max i.e. Math.max.
    public static double findMaximumUsingMathClassStaticMethodMax(double a, double b, double c) {
        double maxValue = Math.max(a, Math.max(b, c));
        return maxValue;
    }

}