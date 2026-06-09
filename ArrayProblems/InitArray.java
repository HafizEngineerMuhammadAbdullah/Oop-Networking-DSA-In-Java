//| Initializing an array using command-line arguments.
public class InitArray 
 {
  public static void main( String args[])
  {
 // check number of command-line arguments
  if (args.length!=3){//if the user gives insufficient number of command-line arguments.
  System.out.printf(
  "Error: Please re-enter the entire command, including%n" +
  "an array size, initial value and increment.%n");
 }
 else
 {
 // get array size from first command-line argument 
 int arrayLength = Integer.parseInt(args[0]);//if the user gives sufficient number of command-line arguments.
 int[] array = new int[arrayLength];
 //get the initial value of array from the second command-line arguments.  
 int initialValue = Integer.parseInt(args[1]);
 //get the increment  value of array from the third command-line arguments.
 int increment = Integer.parseInt(args[2]);
 for(int i=0;i<array.length;i++){
     array[i]=initialValue+increment*i;
 }
 System.out.printf("%s%8s%n","Index","Value");
 for(int i=0;i<array.length;i++){
    System.out.printf("%5d%8d%n",i,array[i]);
 }
 }
 // kaaif besharm hai 
 }
 }
