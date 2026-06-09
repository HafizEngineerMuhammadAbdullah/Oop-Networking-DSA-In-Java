import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class OptimizedWayOfReadTextFileVersion3 {
    //method that print Region Name and its corresponding sum values.
    public static void printArr(double[] arr, int j) {
        if (j >= arr.length) 
          return;
        String[] regions = { "North", "South", "East", "West" };
        System.out.printf("%s: %.2f\n", regions[j], arr[j]);
        printArr(arr, ++j);
    }

    public static void main(String[] args) {
        System.out.println("\n \t \t \t \t \t \t \t Program to Read Text File and Calculate Region Wise Sum");
        System.out.println("\n \t \t \t \t \t \t \t=========================================================");
       //declare and create an Array. 
        double[] arr = new double[4];

        try (Scanner read = new Scanner(new File("notepad1.txt"))) {
            if (read.hasNextLine()) 
               read.nextLine(); // skip(eliminate) the header
            //loop through last line of file until the file is fully completed. 
            while (read.hasNextLine()) {//check if there is another(next) line available in the file to read
                String[] fields = read.nextLine().split(" ");
                //assign the region name in the String variable "region'. 
                String region = fields[2];
                //convert the String price into dounle price
                double price = Double.parseDouble(fields[3]);
                //convert the String quantity into Integer qty.
                int qty = Integer.parseInt(fields[4]);
                //calculate the amount
                double amount = price * qty;
                
                int index = switch (region) {
                    case "North" -> 0;
                    case "South" -> 1;
                    case "East"  -> 2;
                    case "West"  -> 3;
                    default -> -1;
                };

                if (index != -1)
                  arr[index] += amount;
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }

        printArr(arr, 0);
    }
}
