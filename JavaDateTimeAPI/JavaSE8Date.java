import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class JavaSE8Date {
    public static void main(String[] args) {
        System.out.println("\n \t \t \t \t \t \t \t Program to Enter a DateFormat and return an Actual Name of Day:...");
        System.out.println("\n \t \t \t \t \t \t \t==========================================================================");
        Scanner read = new Scanner(System.in);
        System.out.println("\n \t \t \t \t \t \t \t \t Enter a Date Format used in your Area(country):...");
        String dateStr = read.nextLine();
        //create an object of class 'DateTimeFormatter' and pass an argument of the variable which was declared to specify the date format in the static method "ofPattern".
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        //create an object of class 'java.time.LocalDate' and pass two arguments in the static method.
        LocalDate localDate = LocalDate.parse(dateStr,dateFormatter);
        //Get the day of Week.
        //String dayOfWeek = localDate.getDayOfWeek().name();
        String dayOfWeek = localDate.format(DateTimeFormatter.ofPattern("EEEE"));
        System.out.printf("%s : %s","Day Of the Week",dayOfWeek);
        System.out.println("\n \t \t \t \t \t \t \t \t \t Thankyou! for using this code");



    }
}
