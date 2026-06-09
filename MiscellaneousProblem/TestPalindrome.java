import java.util.Scanner;
public class TestPalindrome{
    public static boolean CheckPalindrome(String str,int idx1,int idx2,int size){
     if((idx1==size)&&(idx2<=-1)){   //basecase
          return true;
     }

    char currchar1=str.charAt(idx1);
    char currchar2=str.charAt(idx2);
     if(currchar1==currchar2){
        CheckPalindrome(str,++idx1,--idx2,size);//recursive step
     }
     else{
       return false;
     }
    }
    public static void main(String[] args){
      CheckPalindrome("racecar",0,6,7);
    }
}