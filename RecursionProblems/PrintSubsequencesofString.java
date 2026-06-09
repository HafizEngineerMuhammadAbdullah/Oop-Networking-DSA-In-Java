abpublic class PrintSubsequencesofString{
    public static void printSubsequences(String str,int idx,String newString){
        if(idx==str.length()){
            System.out.println("\n \t \t \t \t \t \t The Subsequences of the whole string is: "+"\n \t \t \t \t \t \t \t "+newString);
            return;
        }
        char currchar=str.charAt(idx);
        //Choice1: to be
        printSubsequences(str,idx+1,newString+currchar);
        //Choice2:not to be
        printSubsequences(str,idx+1,newString);
    }
    public static void main(String[] args){
        System.out.println("\n \t \t \t \t \t \t \t Program to print the subsequences of the string:...");
        System.out.println("\n \t \t \t \t \t \t \t=====================================================");
        java.util.Scanner read=new java.util.Scanner(System.in);
        System.out.println("\n \t \t \t \t \t \t \t \t Enter any string:...");
        String str=read.nextLine();
        int idx=0;
        String newString="";
        printSubsequences(str,idx,newString);
    }
}