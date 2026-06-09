import java.util.Scanner;
//Program to find the roots of a given function (equation) using Bisection Method:
public class FindRootsUsingBisectionMethod{

   private static double f(double x){
      return 2 * x * x * x - 2 * x - 5;
   }
       
    //function that perform Bisection Method.
       public static void BisectionMethod(float a,float b,float c,double ya,double yb,double yc){
        while(Math.abs(yc) > 1e-6){
              c = (a + b)/2;//evaluate the mid value in the given interval.
              yc = f(c);
             if(Math.abs(yc) <= 1e-6){ 
               break;
             }
             ya = f(a);
             yb = f(b);
             if(yc < 0 && yc * yb < 0){
                a = c;
               // continue;
             }
             else if(yc < 0 && ya * yc < 0){
                b = c;
                //continue;
             }             
             else if(yc > 0 && ya * yc < 0){
                b = c;
                //continue;
             }
             else if(yc > 0 && yc * yb < 0){
                a = c;
                //continue;
             }  
        }
        System.out.println("\n \t \t \t \t \t \t \t  Hence "+c+" is the approximate root(solution) of 2x^3-2x-5 using Bisection Method...");
        return;
       }


    public static void main(String[] args){
           System.out.println("\n \t \t \t \t \t \t \t Program to find the roots of a given function (equation) using Bisection Method:...");
           System.out.println("\n \t \t \t \t \t \t \t=====================================================================================");
           Scanner read = new Scanner(System.in);
           //take the value of 'a' as input from the user:
           System.out.println("\n \t \t \t \t \t \t \t \t Please,put(substitute) the value of a:...");
           float a = read.nextFloat();
           //take the value of 'b' as input from the user:
           System.out.println("\n \t \t \t \t \t \t \t \t Please,put(substitute) the value of b:...");
           float b = read.nextFloat();
           double yc = f((a+b)/2);//declare and initialize yc.
           float c = 0;//declare and initialize c.
           double ya = f(a);
           double yb = f(b);
           double y = ya * yb;
           // if y<0 then call the Bisection Method to find the root of an equation.
           if(y < 0){
              BisectionMethod(a,b,c,ya,yb,yc);
           }
           // else again take input from the user. 
           else{
            while(!(y < 0)){
            //retrieve(get) appropriate value of 'a' and 'b' from the user again and again till the value of y < 0:
            System.out.println("\n \t \t \t \t \t \t \t \t Please, input the suitable value of 'a' and 'b' when a < b:...");
            a = read.nextFloat();
            b = read.nextFloat();
            yc = f((a+b)/2) ;
            c = 0;
            ya = f(a);
            yb = f(b);
            y = ya * yb;
           // continue;
           }
           BisectionMethod(a,b,c,ya,yb,yc);
           }
           read.close();
    }
}