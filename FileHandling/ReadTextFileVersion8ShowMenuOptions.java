import java.util.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ReadTextFileVersion8ShowMenuOptions {

    // method that print Region Name and its corresponding sum values.
    public static void printArr(double[] arr, int j) {
        if (j >= arr.length)
            return;
        String[] regions = { "North", "South", "East", "West" };
        System.out.printf("%s: %.2f\n", regions[j], arr[j]);
        printArr(arr, ++j);
    }

    // method that find region wise sum
    public static void regionWiseSum() {
        System.out.println("\n \t \t \t \t \t \t \t Program to Read Text File and Calculate Region Wise Sum");
        System.out.println("\n \t \t \t \t \t \t \t=========================================================");
        // declare and create an Array.
        double[] arr = { 0, 1, 2, 3 };

        try (Scanner read = new Scanner(new File("notepad1.txt"))) {
            if (read.hasNextLine())
                read.nextLine(); // skip(eliminate) the header
            // loop through last line of file until the file is fully completed.
            while (read.hasNextLine()) {// check if there is another(next) line available in the file to read
                String[] fields = read.nextLine().split(" ");
                // assign the region name in the String variable "region'.
                String region = fields[3];
                // convert the String price into double price
                double price = Double.parseDouble(fields[4]);
                // convert the String quantity into Integer qty.
                int qty = Integer.parseInt(fields[5]);
                // calculate the amount
                double amount = price * qty;

                int index = switch (region) {
                    case "North" -> 0;
                    case "South" -> 1;
                    case "East" -> 2;
                    case "West" -> 3;
                    default -> -1;
                };

                if (index != -1)
                    arr[index] += amount;
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }

        printArr(arr, 0);
        return;
    }

    // method that find an EmployID wise Sum:
    public static void empIDWiseSum() {
        System.out
                .println("\n \t \t \t \t \t \t \t Program to Read a Text File and Calculate an EmployID wise Sum:...");
        System.out.println(
                "\n \t \t \t \t \t \t \t=======================================================================");
        // declare and initialize the amount variable
        double amount = 0.0;
        // Create an Empty HashMap:
        HashMap<String, Double> empTotal = new HashMap<>();

        // passed the file Name as an argument to the object of class File Constructor.
        File myFile = new File("notepad1.txt");
        // open and reads the file data using Object of class Scanner.
        try (Scanner read = new Scanner(myFile)) {
            // skip(eliminate) the header.
            if (read.hasNextLine()) {// check if there is next(at least one more) line available in the file to read.
                read.nextLine();// reads the current Line.
            }
            while (read.hasNextLine()) {// check again whether there is another line available in the file to read.
                String[] fields = read.nextLine().split(" ");// read one full line of text,split it into parts and store
                                                             // it in the String array.
                // assign the name of EmployID into String "empID".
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
        for (HashMap.Entry<String, Double> entry : empTotal.entrySet()) {
            System.out.printf("%s : %.2f%n", entry.getKey(), entry.getValue());
        }
        return;
    }

    // method that find Product wise sum:
    public static void productWiseSum() {
        System.out.println("\n \t \t \t \t \t \t \t Program to Read Text File and Calculate Product Wise Sum:...");
        System.out.println("\n \t \t \t \t \t \t \t================================================================");
        // declare and initialize amount variable:
        double amount = 0.0;
        // declare and Create an Empty HashMap.
        HashMap<String, Double> productTotal = new HashMap<>();// it looks like a table or dictionary in which the data
                                                               // is stored in the form of key-value pairs.

        // create a File object and passed the file name to the constructor of object of
        // classFile.
        File myFile = new File("notepad1.txt");
        // open and read the File data using object of class Scanner.
        try (Scanner read = new Scanner(myFile)) {
            // eliminate(skip) the header.
            if (read.hasNextLine()) {// if another(next) line available in the file to read.
                read.nextLine();// read one full line of text and flush it.
            }
            // continue reading the file until the text file completed.
            while (read.hasNextLine()) {// check if there is next(another) line available in the file to read.
                String[] fields = read.nextLine().split(" ");// read the current line,split it into separate
                                                             // pieces(fields).
                // assign the product Name into String "prodName"
                String productName = fields[2];
                // change the String price into double "price"
                double price = Double.parseDouble(fields[4]);
                // change the string qty into Integer "qty"
                int qty = Integer.parseInt(fields[5]);
                // calculate the amount.
                amount = price * qty;
                // check if the productName is already exists in HashMap in the form of
                // key-value pairs.
                if (productTotal.containsKey(productName)) {// if so then update only amount value in the key-value
                                                            // pair.
                    productTotal.put(productName, productTotal.get(productName) + amount);
                } else {
                    productTotal.put(productName, amount);// else insert the new key-value pairs(i.e.productName-amount)

                }

            }
            read.close();// close the file.
        } catch (FileNotFoundException e) {
            System.out.println("File Not Found!");
        }
        // print the Header
        System.out.printf("%-15s %10s", "ProductName", "TotalAmount");
        // print the nextLine.
        System.out.println();
        // print the total amount value of each productName from the HashMap.
        for (String key : productTotal.keySet()) {
            System.out.printf("%s : %.2f%n", key, productTotal.get(key));
        }
        return;
    }

    // method that convert the date into month name
    public static String myMonthName(String dateStr) {
        // Define the date format
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        // parse the date string into a LocalDate object
        LocalDate date = LocalDate.parse(dateStr, dateFormatter);
        // Get the month name
        String monthName = date.format(DateTimeFormatter.ofPattern("MMMM"));
        // return from the function
        return monthName;
    }

    // method that find month wise sum
    public static void monthWiseSum() {
        System.out.println("\n \t \t \t \t \t \t \t \t Program to Read a Text File and Calculate Month Wise Sum:...");
        System.out.println("\n \t \t \t \t \t \t \t \t==============================================================");
        // declare and initialize the amount variable
        double amount = 0.0;
        // create an Empty HashMap.
        HashMap<String, Double> monthTotal = new HashMap<>();// it looks like a table and Dictionary in which data is
                                                             // stored in the form of key-value pairs

        // create an object of class File
        File myFile = new File("notepad1.txt");
        // open and read the File data using object of class Scanner
        try (Scanner read = new Scanner(myFile)) {
            // skip(eliminate) the header
            if (read.hasNextLine()) {// if there is another(next) line available in the file to read
                read.nextLine();// read the full line of text and flush it.
            }
            // continue reading the file until the file is completed.
            while (read.hasNextLine()) {// check if there is more line available in the file to read.
                String[] fields = read.nextLine().split("\\s+");// read one full line of text from the file,split into
                                                                // separate pieces(fields).
                // assign DateFormat into String "dayTotal".
                String dateStr = fields[0];
                String monthName = myMonthName(dateStr);
                // convert the String price into double "price"
                double price = Double.parseDouble(fields[4]);
                // convert the String qty into int "qty"
                int qty = Integer.parseInt(fields[5]);
                // calculate the amount
                amount = qty * price;
                // if the "dayName" is already exists in HashMap then update its corresponding
                // amount value.
                if (monthTotal.containsKey(monthName)) {
                    monthTotal.put(monthName, monthTotal.get(monthName) + amount);// <objectName>.get(<key>)=>return the
                                                                                  // corresponding value of key.
                } else {
                    monthTotal.put(monthName, amount);// else insert a new dayName-amount in the form of pairs(key-value
                                                      // pairs)
                }

            }
            read.close();// close the file
        } catch (FileNotFoundException e) {
            System.out.println("File Not Found!");
        }
        // print the header
        System.out.printf("%s : %s%n", "MonthName", "TotalAmount");
        // print the total amount of each Day Name from the HashMap.
        for (String key : monthTotal.keySet()) {
            System.out.printf("%s  :  %.2f%n", key, monthTotal.get(key));
        }
        return;
    }

    // method that convert the date into day name
    public static String myDayOfWeek(String dateStr) {
        // Define the date format
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        // parse the date string into a LocalDate object
        LocalDate date = LocalDate.parse(dateStr, dateFormatter);
        // Get the day of week
        String dayOfWeek = date.format(DateTimeFormatter.ofPattern("EEEE"));
        // return from the function
        return dayOfWeek;
    }

    // method that find day wise sum
    public static void dayWiseSum() {
        System.out.println("\n \t \t \t \t \t \t \t \t Program to Read a Text File and Calculate Day Wise Sum:...");
        System.out.println("\n \t \t \t \t \t \t \t \t==============================================================");
        // declare and initialize the amount variable
        double amount = 0.0;
        // create an Empty HashMap.
        HashMap<String, Double> dayTotal = new HashMap<>();// it looks like a table and Dictionary in which data is
                                                           // stored in the form of key-value pairs

        // create an object of class File
        File myFile = new File("notepad1.txt");
        // open and read the File data using object of class Scanner
        try (Scanner read = new Scanner(myFile)) {
            // skip(eliminate) the header
            if (read.hasNextLine()) {// if there is another(next) line available in the file to read
                read.nextLine();// read the full line of text and flush it.
            }
            // continue reading the file until the file is completed.
            while (read.hasNextLine()) {// check if there is more line available in the file to read.
                String[] fields = read.nextLine().split(" ");// read one full line of text from the file,split into
                                                             // separate pieces(fields).
                // assign DateFormat into String "dayTotal".
                String dateStr = fields[0];
                String dayName = myDayOfWeek(dateStr);
                // convert the String price into double "price"
                double price = Double.parseDouble(fields[4]);
                // convert the String qty into int "qty"
                int qty = Integer.parseInt(fields[5]);
                // calculate the amount
                amount = qty * price;
                // if the "dayName" is already exists in HashMap then update its corresponding
                // amount value.
                if (dayTotal.containsKey(dayName)) {
                    dayTotal.put(dayName, dayTotal.get(dayName) + amount);// <objectName>.get(<key>)=>return the
                                                                          // corresponding value of key.
                } else {
                    dayTotal.put(dayName, amount);// else insert a new dayName-amount in the form of pairs(key-value
                                                  // pairs)
                }

            }
            read.close();// close the file
        } catch (FileNotFoundException e) {
            System.out.println("File Not Found!");
        }
        // print the header
        System.out.printf("%s : %s%n", "DayName", "TotalAmount");
        // print the total amount of each Day Name from the HashMap.
        for (String key : dayTotal.keySet()) {
            System.out.printf("%s  :  %.2f%n", key, dayTotal.get(key));
        }
        return;
    }

    // method that find the total amount:
    public static void totalAmount() {
        double total = 0.0;

        // creating an object of class "File".
        File salesDataFile = new File("notepad1.txt");
        // reads the data from the passed file as an argument using the object of class
        // Scanner.
        try (Scanner read = new Scanner(salesDataFile)) {
            // eliminate the header.
            if (read.hasNextLine()) {// check if there is another line available in the file to read.
                read.nextLine();
            }
            // read each line,calculate the amount and stored it in the variable total.
            while (read.hasNextLine()) {
                String line = read.nextLine();
                String[] fields = line.split(" ");
                double price = Double.parseDouble(fields[4]);
                int qty = Integer.parseInt(fields[5]);
                double amount = price * qty;
                total += amount;
            }
        } catch (FileNotFoundException e) {
            // some error occurred.
            e.printStackTrace();
        }
        System.out.println("Total: " + total);
        return;

    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println(
                "\n \t \t \t \t \t \t \t Program to Read Text File,perform multiple actions and Show Menu Options:...");
        System.out.println(
                "\n \t \t \t \t \t \t \t==================================================================================");
        while (true) {
            System.out.println("\nMenu Options:...");
            System.out.println("1.Calculate Region wise Sum");
            System.out.println("2.Calculate EmployID wise Sum");
            System.out.println("3.Calculate Product wise Sum");
            System.out.println("4.Calculate Month wise Sum");
            System.out.println("5.Calculate Day wise Sum");
            System.out.println("6.Calculate Total Amount");
            System.out.println("7.Exit from the Program");
            System.out.println("\n \t \t \t \t \t \t \t Which Actions do you want to perform:...");
            int choice = scan.nextInt();
            switch (choice) {
                case 1:
                    regionWiseSum();
                    break;
                case 2:
                    empIDWiseSum();
                    break;
                case 3:
                    productWiseSum();
                    break;
                case 4:
                    monthWiseSum();
                    break;
                case 5:
                    dayWiseSum();
                    break;
                case 6:
                    totalAmount();
                    break;
                case 7:
                    System.out.println("Good Bye from the program!");
                    return;
                default:
                    System.out.println("Invalid Input!\ndo you want to continue taking input(Y|N)");
                    String choose = scan.nextLine();
                    if (choose.equalsIgnoreCase("N")) {
                        return;
                    }
            }

        }
    }
}
