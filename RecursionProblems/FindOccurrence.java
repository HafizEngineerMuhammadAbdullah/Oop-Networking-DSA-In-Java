import java.util.Scanner;
public class FindOccurrence{
    public static void Occurrence(String str,int size,int idx,char element)
    {
        public static int first=-1;
        public static int last=-1;
        if(idx==str.length()){
            System.out.println("\n \t \t \t \t \t \t The first Occurrence of the Element is at index no. "+first);
            System.out.println("\n \t \t \t \t \t \t The last Occurrence of the Element is at index no. "+last);
            return;
        }
        char currchar=str.charAt(idx);
        if(currchar==element)
        {
            if(first==-1)
             first=idx;
            // Occurrence(arr,size,idx+1,element);
             else
             last=idx;
        }
        Occurrence(str,size,idx+1,element);
    }
   public static void main(String[] args){
    Scanner scan=new Scanner(System.in);
    System.out.println("\n \t \t \t \t \t \t Program to Find the Occurrence of the first and last Occurrence of the Element:...");
    System.out.println("\n \t \t \t \t \t \t===================================================================================");
    System.out.println("\n \t \t \t \t \t \t Enter a String:...");
    String str=scan.nextLine();
    int size=str.length()-1;
    System.out.println("\n \t \t \t \t \t \t \t Enter a character element:...");
    char element=scan.next().charAt(0);
    int idx=0;
 
    Occurrence(str,size,idx,element);
    
   }
}