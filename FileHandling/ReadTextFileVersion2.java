import java.util.*;
import java.io.*;
public class ReadTextFileVersion2 {
    public static void main(String[] args) {
        double total = 0;
        try{
        //creating an object of class "File".
        File salesDataFile = new File("notepad1.txt");
        //reads the data from the passed file as an argument using the object of class Scanner. 
            Scanner read = new Scanner(salesDataFile);
            //eliminate the header.
            if(read.hasNextLine()){//check if there is another line available in the file to read.
                 read.nextLine();
            }
            //read each line,calculate the amount and stored it in the variable total.
            while(read.hasNextLine()){
                String line = read.nextLine();
                String[] fields =  line.split("\\s+");
                double price = Double.parseDouble(fields[4]);
                int qty = Integer.parseInt(fields[5]);
                double amount = price * qty;
                total += amount;
            }
        } catch (FileNotFoundException e) {
            //some error occurred.
            e.printStackTrace();
            // e.getStackTrace().toString();
        }
        System.out.println("Total: "+total);
    }
}
