import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ReadTextFileVersion7DayWiseSum {
    //method that convert the date into day name
    public static String myDayOfWeek(String dateStr){
        //Define the date format
         DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
         //parse the date string into a LocalDate object
         LocalDate date = LocalDate.parse(dateStr,dateFormatter);
         //Get the day of week
         String dayOfWeek = date.format(DateTimeFormatter.ofPattern("EEEE"));
         //return from the function
         return dayOfWeek;
    }
    public static void main(String[] args) {
        System.out.println("\n \t \t \t \t \t \t \t \t Program to Read a Text File and Calculate Day Wise Sum:...");
        System.out.println("\n \t \t \t \t \t \t \t \t==============================================================");
        //declare and initialize the amount variable
        double amount = 0.0;
        //create an Empty HashMap.
        HashMap<String,Double> dayTotal = new HashMap<>();//it looks like a table and Dictionary in which data is stored in the form of key-value pairs 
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
            String[] fields = read.nextLine().split(" ");//read one full line of text from the file,split into separate pieces(fields). 
            //assign DateFormat into String "dayTotal".  
            String dateStr = fields[0];
            String dayName = myDayOfWeek(dateStr);
            //convert the String price into double "price"
            double price = Double.parseDouble(fields[4]);
            //convert the String qty into int "qty"
            int qty = Integer.parseInt(fields[5]);
            //calculate the amount
            amount = qty * price;
            //if the "dayName" is already exists in HashMap then update its corresponding amount value. 
            if(dayTotal.containsKey(dayName)){
                 dayTotal.put(dayName,dayTotal.get(dayName)+amount);//<objectName>.get(<key>)=>return the corresponding value of key.
            } else{
                dayTotal.put(dayName,amount);//else insert a new dayName-amount in the form of pairs(key-value pairs)
            }

        } 
         read.close();//close the file   
         } catch(FileNotFoundException e){
             System.out.println("File Not Found!");
         }
         //print the header
         System.out.printf("%s : %s%n","DayName","TotalAmount");
         //print the total amount of each Day Name from the HashMap. 
        for(String key: dayTotal.keySet()){
            System.out.printf("%s  :  %.2f%n",key,dayTotal.get(key));
        }
         
    }
}
