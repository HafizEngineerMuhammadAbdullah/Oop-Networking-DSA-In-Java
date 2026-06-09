import java.util.Scanner;
import java.util.ArrayList;

public class GPACalculator {

   private static double calculateGPA(String name, int courses, Scanner input) {
      ArrayList<String> courseName = new ArrayList<>();
      ArrayList<Double> courseGPA = new ArrayList<>();
      ArrayList<Integer> creditHours = new ArrayList<>();
      for (int j = 0; j < courses; j++) {

         System.err.println(
               "\n \t \t \t \t \t \t \t \t \t Kindly," + name + ", Enter your course name for calculating the GPA:...");
         courseName.add(j, input.nextLine());
         System.out.println("\n \t \t \t \t \t \t \t \t \t Kindly," + name + ", Enter your GPA of course " + (j + 1)
               + ":" + courseName.get(j));
         courseGPA.add(j, input.nextDouble());
         System.out.println("\n \t \t \t \t \t \t \t \t \t Please," + name + ", Enter your credit hours of course" + ":"
               + courseName.get(j));
         creditHours.add(j, input.nextInt());
         input.nextLine();//consume leftover newline.

      }
      double sum = 0;
      double creditHoursSum = 0;
      for (int k = 0; k < courses; k++) {
         creditHoursSum += creditHours.get(k);
         sum += courseGPA.get(k) * creditHours.get(k);
      }
      return sum / creditHoursSum;

   }

   public static void main(String args[]) {
      System.out.println(
            "\n \t \t \t \t \t \t \t \t Program to make a Calculator that can calculate GPA of the given course and CGPA of the whole semester:... ");
      System.out.println(
            "\n \t \t \t \t \t \t \t \t==============================================================================================================");
      Scanner input = new Scanner(System.in);
      int i = 0;
      System.out.println("\n \t \t \t \t \t \t \t \t \t \t Enter your dear name:...");
      String name = input.nextLine();
      String scan = "Y";
      while (!(scan.equalsIgnoreCase("N"))) {
         System.out.println("\n \t \t \t \t \t \t \t \t \t \t How many courses do you have in this Semester:...");
         int courses = input.nextInt();
         input.nextLine();//consume leftover newline.

         double cgpa = calculateGPA(name, courses, input);
         System.out.println("\n \t \t \t \t \t \t \t \t \t \t " + name + " Your GPA in this Semester is:..."
               + "\n \t \t \t \t \t \t \t \t \t \t " + cgpa);
         if (cgpa >= 3.0) {
            System.out.println("\n \t \t \t \t \t \t \t \t Wow Congratulation " + name
                  + "! Your CGPA in this Semester is Awesome.Keep it up! and put your efforts keeping");
         } else {
            System.out.println("\n \t \t \t \t \t \t \t \t \t Don't be Discouraged " + name
                  + "! Work Harder to improve your CGPA of the next Semester");
         }
         System.out.println("\n \t \t \t \t \t \t \t \t \t \t " + name
               + " ! Would you like to calculate CGPA for the next Semester (Y/N)?:...");
         scan = input.nextLine();
      }
      System.out
            .println("\n \t \t \t \t \t \t \t \t \t \t Thankyou" + name + " for using the GPA Calculator.GoodBye!");
      input.close();
   }
}
