public class FindSystemTime{
    public static void main(String[] args){
        long currentTime=System.currentTimeMillis();
        System.out.println("current time in milliseconds: "+currentTime);
        // int x=10;
        // int y=20;
        // if(x<y)
        // {
        //     System.out.printf("%d is less than %d",x,y);
        // }
        // else if(x>y){
        //     System.out.printf("%d is greater than %d",x,y); 
        // }
        // else{
        //     System.out.printf("%d is equal to %d",x,y);
        // }
        long currentTimeInSeconds=currentTime/1000;
        System.out.println("current time in seconds is: "+currentTimeInSeconds);
    }
}