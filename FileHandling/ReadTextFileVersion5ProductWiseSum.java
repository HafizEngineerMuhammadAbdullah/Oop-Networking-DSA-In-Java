import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;
import java.io.FileNotFoundException;
import java.io.File;
public class ReadTextFileVersion5ProductWiseSum {
    public static void main(String[] args) {
        System.out.println("\n \t \t \t \t \t \t \t Program to Read Text File and Calculate Product Wise Sum:...");
        System.out.println("\n \t \t \t \t \t \t \t================================================================");
        //declare and initialize amount variable:
        double amount = 0.0;
        //declare and Create an Empty HashMap.
        HashMap<String,Double> productTotal = new HashMap<>();//it looks like a table or dictionary in which the data is stored in the form of key-value pairs. 
        try{
            //create a File object and passed the file name to the constructor of object of classFile.
            File myFile = new File("notepad1.txt");
            //open and read the File data using object of class Scanner.
            Scanner scan = new Scanner(myFile);
            //eliminate(skip) the header.
            if(scan.hasNextLine()){//if another(next) line available in the file to read.
                scan.nextLine();//read one full line of text and flush it.
            } 
            //continue reading the file until the text file completed.  
            while(scan.hasNextLine()){//check if there is next(another) line available in the file to read.
                String[] fields = scan.nextLine().split(" ");//read the current line,split it into separate pieces(fields).
                //assign the product Name into String "prodName"
                String productName = fields[2];
                //change the String price into double "price"
                double price = Double.parseDouble(fields[4]);
                //change the string qty into Integer "qty"
                int qty = Integer.parseInt(fields[5]);
                //calculate the amount.
                amount = price * qty;
                //check if the productName is already exists in HashMap in the form of key-value pairs.
                if(productTotal.containsKey(productName)){//if so then update only amount value in the key-value pair.
                    productTotal.put(productName,productTotal.get(productName)+amount);
                } else{
                    productTotal.put(productName,amount);//else insert the new key-value pairs(i.e.productName-amount)

                }
                
            }
            scan.close();//close the file.
        } catch(FileNotFoundException e){
            System.out.println("File Not Found!");
        }
        //print the Header
        System.out.printf("%-15s %10s","ProductName","TotalAmount");
        //print the nextLine.
        System.out.println();
        //print the total amount value of each productName from the HashMap.
        for(String key: productTotal.keySet()){
             System.out.printf("%s : %.2f%n",key,productTotal.get(key));
        } 
    }
}
