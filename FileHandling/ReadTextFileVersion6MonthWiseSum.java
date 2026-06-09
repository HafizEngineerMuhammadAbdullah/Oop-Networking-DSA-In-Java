import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.*;
import java.util.Map;

public class ReadTextFileVersion6MonthWiseSum {

    //method that convert the date into month name
    public static String myMonthName(String dateStr){
        //Define the date format
         DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
         //parse the date string into a LocalDate object
         LocalDate date = LocalDate.parse(dateStr,dateFormatter);
         //Get the month name
         String monthName = date.format(DateTimeFormatter.ofPattern("MMMM"));
         //return from the function
         return monthName;
    }
    public static void main(String[] args) {
        System.out.println("\n \t \t \t \t \t \t \t \t Program to Read a Text File and Calculate Month Wise Sum:...");
        System.out.println("\n \t \t \t \t \t \t \t \t==============================================================");
        //declare and initialize the amount variable
        double amount = 0.0;
        //create an Empty HashMap.
        HashMap<String,Double> monthTotal = new HashMap<>();//it looks like a table and Dictionary in which data is stored in the form of key-value pairs 
         try {
        //create an object of class File
        File myFile = new File("notepad1.txt");
        //open and read the File data using object of class Scanner
        java.util.Scanner read = new java.util.Scanner(myFile);
        //skip(eliminate) the header
        if(read.hasNextLine()){//if there is another(next) line available in the file to read
           read.nextLine();//read the full line of text and flush it.
        }
        //continue reading the file until the file is completed.
        while(read.hasNextLine()){//check if there is more line available in the file to read.
            String[] fields = read.nextLine().split("\\s+");//read one full line of text from the file,split into separate pieces(fields). 
            //assign DateFormat into String "dayTotal".  
            String dateStr = fields[0];
            String monthName = myMonthName(dateStr);
            //convert the String price into double "price"
            double price = Double.parseDouble(fields[4]);
            //convert the String qty into int "qty"
            int qty = Integer.parseInt(fields[5]);
            //calculate the amount
            amount = qty * price;
            //if the "dayName" is already exists in HashMap then update its corresponding amount value. 
            if(monthTotal.containsKey(monthName)){
                 monthTotal.put(monthName,monthTotal.get(monthName)+amount);//<objectName>.get(<key>)=>return the corresponding value of key.
            } else{
                monthTotal.put(monthName,amount);//else insert a new dayName-amount in the form of pairs(key-value pairs)
            }

        } 
         read.close();//close the file   
         } catch(FileNotFoundException e){
             System.out.println("File Not Found!");
         }
         //print the header
         System.out.printf("%s : %s%n","MonthName","TotalAmount");
         //print the total amount of each Day Name from the HashMap. 
        for(String key: monthTotal.keySet()){
            System.out.printf("%s  :  %.2f%n",key,monthTotal.get(key));
        }
         
    }
}

    
