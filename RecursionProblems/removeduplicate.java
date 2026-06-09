public class removeduplicate{
   public static boolean map[]=new boolean[26];
//    for(int i=0;i<map.length;i++){
//        map[i]=false;
//    }
    public static void removeDuplicate(String str,int idx,String newString){
          //base case
          if(idx==str.length()){
            System.out.println("\n \t \t \t \t \t \t The new String after removing all the duplicate elements is: "+newString);
            return;
          }
        char currchar=str.charAt(idx);
        if(map[currchar-'a']==true){
            removeDuplicate(str,++idx,newString);
        } else{
            newString+=currchar;
            map[currchar-'a']=true;
            removeDuplicate(str,++idx,newString);
        }

    }
    public static void main(String[] args){
        System.out.println("\n \t \t \t \t \t \t Program to remove the duplicate elements from the String:...");
        System.out.println("\n \t \t \t \t \t \t===============================================================");
        removeDuplicate("abbccda",0,"");

    }
}