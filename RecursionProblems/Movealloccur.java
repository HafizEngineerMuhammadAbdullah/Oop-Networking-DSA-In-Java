import java.util.*;
public class Movealloccur{
    public static void movealloccur(String str,int idx,int count,String newString){
        if(idx==str.length()){
            for(int i=0;i<count;i++){
                newString+='x';
            }
            System.out.println("\n \t \t \t \t \t \t "+newString);
            return;
        }


    char currchar=str.charAt(idx);
    if(currchar=='x'){
        count++;
        movealloccur(str,idx+1,count,newString);
    }
    else{
        newString+=currchar;
        movealloccur(str,idx+1,count,newString);
    }
    }
    public static void main(String[] args){
        Scanner read=new Scanner(System.in);
        System.out.println("\n \t \t \t \t \t Program to Move All Occurrences to the end of the String:...");
        System.out.println("\n \t \t \t \t \t==============================================================");
        String str="axbcxdxx";
        int idx=0,count=0;
        String newString="";
        movealloccur(str,idx,count,newString);


}

}
