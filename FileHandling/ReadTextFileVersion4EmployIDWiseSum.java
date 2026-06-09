import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;

public class ReadTextFileVersion4EmployIDWiseSum {
    public static void main(String[] args) {
        System.out
                .println("\n \t \t \t \t \t \t \t Program to Read a Text File and Calculate an EmployID wise Sum:...");
        System.out.println(
                "\n \t \t \t \t \t \t \t=======================================================================");
        // declare and initialize the amount variable
        double amount = 0.0;
        // Create an Empty HashMap:
        HashMap<String, Double> empTotal = new HashMap<>();
        try {
            // passed the file Name as an argument to the object of class File Constructor.
            File myFile = new File("notepad1.txt");
            // open and reads the file data using Object of class Scanner.
            Scanner read = new Scanner(myFile);
            // skip(eliminate) the header.
            if (read.hasNextLine()) {// check if there is next(at least one more) line available in the file to read.
                read.nextLine();// reads the current Line.
            }
            while (read.hasNextLine()) {// check again whether there is another line available in the file to read.
                String[] fields = read.nextLine().split(" ");// read one full line of text,split it into parts and store
                                                             // it in the String array.
                // assign the EmployID into String "empID".
                String empID = fields[1];
                // change the String price into double "price".
                double price = Double.parseDouble(fields[4]);
                // change the String quantity into Integer "qty".
                int qty = Integer.parseInt(fields[5]);
                // Calculate the amount.
                amount = price * qty;
                // if the empID already exists in the HashMap it means that it has been stored
                // in the HashMap then update only its amount value .
                if (empTotal.containsKey(empID)) {
                    empTotal.put(empID, empTotal.get(empID) + amount);// update the existed empID amount value.
                } else {
                    empTotal.put(empID, amount);// else insert the new key value(i.e.employID and amount) pairs.
                }

            }
            read.close();// close the File
        } catch (FileNotFoundException e) {
            // handle exception
            System.out.println("File Not Found!");
        }
        // print the Header
        System.out.printf("%s%-10s", "EmployID", "TotalAmount");
        // print the nextLine.
        System.out.println();
        // print the total amount of each employID from the HashMap.
        for (Map.Entry<String, Double> entry : empTotal.entrySet()) {
            System.out.printf("%s : %.2f%n", entry.getKey(), entry.getValue());
        }

    }
}
