import java.util.Scanner;
//Program to find the roots of a given function (equation) using  Regula Falsi(False Position) Method:
public class FindRootsUsingRegulaFalsiMethod{
       
    //function that perform False Position(RegulaFalsi) Method.
       public static void FalsePositionMethod(double a,double b,double x,double ya,double yb,double yx){
        while(yx != 0){
              x = (a * yb - b * ya)/(yb - ya);//evaluate the 'x' value in the given intervel.
              yx = x * x - 3;
             if(yx == 0){ 
               break;
             }
             ya = a * a - 3;
             yb = b * b - 3;
             if(yx < 0 && yx * yb < 0){
                a = x;
                continue;
             }
             else if(yx < 0 && ya * yx < 0){
                b = x;
                continue;
             }             
             else if(yx > 0 && ya * yx < 0){
                b = x;
                continue;
             }
             else if(yx > 0 && yx * yb < 0){
                a = x;
                continue;
             }  
        }
        System.out.println("\n \t \t \t \t \t \t \t  Hence "+x+" is the approximate root(solution) of '2x^3-2x-5' using Regula Falsi(False Position) Method...");
        return;
       }


    public static void main(String[] args){
           System.out.println("\n \t \t \t \t \t \t Program to find the roots of a given function (equation) using Regula Falsi(False Position) Method:...");
           System.out.println("\n \t \t \t \t \t \t========================================================================================================");
           Scanner read = new Scanner(System.in);
           //take the value of 'a' as input from the user:
           System.out.println("\n \t \t \t \t \t \t \t \t Please,put(substitute) the value of 'a':...");
           double a = read.nextDouble();
           //take the value of 'b' as input from the user:
           System.out.println("\n \t \t \t \t \t \t \t \t Please,put(substitute) the value of 'b':...");
           double b = read.nextDouble();
           double yx = 2;//declare and initialize yx.
           double x = 0;//declare and initialize x.
           double ya = a * a - 3;
           double yb = b * b - 3;
           double y = ya * yb;
           // if y<0 then call the Bisection Method to find the root of an equation.
           if(y < 0){
              FalsePositionMethod(a,b,x,ya,yb,yx);
           }
           // else again take input from the user. 
           else{
            while(!(y < 0)){
            //retrieve(get) appropriate value of 'a' and 'b' from the user again and again till the value of y < 0:
            System.out.println("\n \t \t \t \t \t \t \t \t Please, input the suitable value of 'a' and 'b':...");
            a = read.nextDouble();
            b = read.nextDouble();
            yx = 2;
            x = 0;
            ya = a * a - 3;
            yb = b * b - 3;
            y = ya * yb;
            continue;
           }
           FalsePositionMethod(a,b,x,ya,yb,yx);
           }
    }
}