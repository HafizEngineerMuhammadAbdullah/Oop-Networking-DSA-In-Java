import java.util.Scanner;
// Program to count the positive,negative and zero number input by the user
public class Function1{
  
    public static void main(String[] args){
        System.out.println("\n \t \t \t \t \t \t Program to count the positive,negative and zero number input by the user:...");
        System.out.println("\n \t \t \t \t \t \t==============================================================================");
        
        Scanner scan=new Scanner(System.in);
        System.out.println("\n \t \t \t \t \t \t \tEnter any positive,negative or zero number:...");
        //int n=0;
        //String str;
        int n=0;
        check(0,0,0,n);
   

    }
     public static void check(int positivecount,int negcount,int zerocount,int n){
        Scanner scan=new Scanner(System.in);
        while(true){
           n=scan.nextInt();
          if(n>0){
           positivecount++;
          }
          else if(n==0){
            zerocount++;
          }
          else{
             negcount++;
          }

          System.out.println("Want to Exit:(Y|N)");
          String str=scan.nextLine();
          if(str.equalsIgnoreCase("Y")){
            System.out.println("\n \t \t \t \t \t \t \t \t \t The count of positive,negative and zeros are respectively:...");
            System.out.println("\n \t \t \t \t \t \t \t \t \t "+positivecount+" "+negcount+" "+zerocount);
            break;
          }
        
        }
     }
}