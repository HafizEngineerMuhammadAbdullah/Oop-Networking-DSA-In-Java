import java.util.*;
import java.io.*;

public class ReadTextFileVersion3RegionWiseSum {
    public static void printArr(int arr[], int j) {
        // if the jth value becomes equal to or exceeds the length of array then return
        // the control.
        if (j >= arr.length) {
            return;
        }

        switch (j) {
            // print the 'North' region wise sum.
            case 0:
                System.out.println("North: " + arr[j]);
                printArr(arr, ++j);
                break;
            // print the 'South' region wise sum.
            case 1:
                System.out.println("South: " + arr[j]);
                printArr(arr, ++j);
                break;
            // print the 'East' region wise sum.
            case 2:
                System.out.println("East: " + arr[j]);
                printArr(arr, ++j);
                break;
            // print the 'West' region wise sum.
            case 3:
                System.out.println("West: " + arr[j]);
                printArr(arr, ++j);
                break;
        }

    }

    public static void main(String[] args) {
        System.out.println("\n \t \t \t \t \t \t \t Program to Read the Text File and Calculate the Region Wise Sum:...");
        System.out.println("\n \t \t \t \t \t \t \t======================================================================");
        int j = 0;
        double amount;// declare the amount variable to calculate the amount.
        double price;// declare the price variable to calculate the price.
        int qty;// declare the qty variable to calculate the quantity.
        // declare,create and initialize an Array for storing the region wise sum.
        int arr[] = { 0, 0, 0, 0 };
        try {
            // creating an object of class "File".
            File salesDataFile = new File("notepad1.txt");
            //open and reads the data from the passed file as an argument using the object of class
            // Scanner.
            Scanner read = new Scanner(salesDataFile);
            // eliminate the header.
            if (read.hasNextLine()) {// check if there is another line available in the file to read.
                read.nextLine();// read the one full line of text(header) and flushes it.
            }
            // read each line,calculate the amount and stored it in the array.
            while (read.hasNextLine()) {
                String line = read.nextLine();// read one full line of text and stored it in the local variable line.
                String[] fields = line.split(" ");
                // loop through the fields array.
                for (int i = 0; i < fields.length; ++i) {
                    if (fields[i].equals("North")) {
                        // change the String price into double
                        price = Double.parseDouble(fields[3]);
                        // change the String Qty into Integer.
                        qty = Integer.parseInt(fields[4]);
                        // calculate the amount.
                        amount = price * qty;
                        // store the amount in the array.
                        arr[0] += amount;
                    } else if (fields[i].equals("South")) {
                        // change the String price into double
                        price = Double.parseDouble(fields[3]);
                        // change the String Qty into Integer.
                        qty = Integer.parseInt(fields[4]);
                        // calculate the amount.
                        amount = price * qty;
                        // store the amount in the array.
                        arr[1] += amount;
                    } else if (fields[i].equals("East")) {
                        // change the String price into double
                        price = Double.parseDouble(fields[3]);
                        // change the String Qty into Integer.
                        qty = Integer.parseInt(fields[4]);
                        // calculate the amount.
                        amount = price * qty;
                        // store the amount in the array.
                        arr[2] += amount;
                    } else if (fields[i].equals("West")) {
                        // change the String price into double
                        price = Double.parseDouble(fields[3]);
                        // change the String Qty into Integer.
                        qty = Integer.parseInt(fields[4]);
                        // calculate the amount.
                        amount = price * qty;
                        // store the amount in the array.
                        arr[3] += amount;
                    }

                }
            }
        } catch (FileNotFoundException e) {
            // some error occurred.
            e.printStackTrace();
        }
        printArr(arr, j);
    }
}
