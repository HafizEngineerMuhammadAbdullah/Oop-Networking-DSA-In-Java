// import java.util.Scanner;
// public class GradeBookusingArray{
//     private String courseName;
//     private int[] grades;
//     //constructor
//     public GradeBookusingArray(String courseName,int[] grades){
//         this.courseName=courseName;
//         this.grades=grades;
//     }
//     //setter function
//      public void setCourseName(String courseName){
//         this.courseName=courseName;
//      }
//      //getter function
//     public String getCourseName(){
//         return courseName;
//      }
//     public void processGrades(){
//         outputGrades();
//         System.out.printf("%nClass Average is:%.2f%n",getAverage());
//         System.out.printf("Lowest Grade is:%d%nHighest Grade is:%d%n%n",getMinimum(),getMaximum());
//         outputBarChart();
//      }
//     public int getMinimum(){
//         int lowGrade=grades[0];
//         for(int grade:grades){
//             if(lowGrade>grade){
//                 lowGrade=grade;
//             }
//         }
//         return lowGrade;
//      }
//     public int getMaximum(){
//      int highGrade=grades[0];
//         for(int grade:grades){
//             if(highGrade<grade){
//                 highGrade=grade;
//             }
//         }
//         return highGrade;
//     }
//     public double getAverage(){
//         int total=0;
//         //loop through grades Array.
//         for(int grade:grades){
//           total+=grade;
//         }
//         return (double) total/grades.length;
//     }
//     public void outputBarChart(){
//         System.out.println("Grade distribution");
//         try{
//         int frequency[]=new int[11];
//         for(int grade:grades)
//           ++frequency[grade/10];
//         for(int i=0;i<frequency.length;i++){
//             if(i==10){
//               System.out.printf("%5d: ",100);
//             }
//             else{
//               System.out.printf("%02d-%02d: ",(i*10),(i*10)+9);
//             }
//               for(int stars=0;stars<frequency[i];i++){
//                 System.out.print("*");
//            }
//               System.out.println();
//         }
//     }
//     catch(Exception e){
//         System.out.println("An error Occured.");
//     }
//     }
//     public void outputGrades(){
//         System.out.printf("The Grades are:%n%n");
//         for(int student=0;student<grades.length;student++){
//            System.out.printf("Student %2d: %3d%n",student+1,grades[student]); 
//         }
//     }
// }
//Program to print a Grade Book Class using Two Dimensional Array to store Grades:
import java.util.Scanner;
public class GradeBookusingArray{
    private String courseName;
    private int[][] grades;
    //Parameterized constructor:
    public GradeBookusingArray(String courseName,int[][] grades){
        this.courseName=courseName;
        this.grades=grades;
    }
    //setter function
     public void setCourseName(String courseName){
        this.courseName=courseName;
     }
     //getter function
    public String getCourseName(){
        return courseName;
     }
    public void processGrades(){
        outputGrades();
       System.out.printf("%n%s %d%n%s %d%n%n",
       "Lowest Grade in the Grade Book is:",getMinimum(),
       "Highest Grade in the Grade Book is:",getMaximum());
        outputBarChart();
     }
    public int getMinimum(){
        int lowGrade=grades[0][0];
        for(int[] studentgrade:grades){
            for(int grade:studentgrade){
            if(lowGrade>grade){
                lowGrade=grade;
            }
            }
        }
        return lowGrade;
     }
    public int getMaximum(){
     int highGrade=grades[0][0];
        for(int[] studentgrade:grades){
            for(int grade:studentgrade){
            if(highGrade<grade){
                highGrade=grade;
            }
            }
        }
        return highGrade;
    }
    public double getAverage(int[] setofgrades){
        int total=0;
        //loop through grades Array for calculating grade average of one array:
        for(int studentgrade:setofgrades){
              total+=studentgrade;
        }
        return (double) total/setofgrades.length;
    }
    public void outputBarChart(){
        System.out.println("Overall Grade distribution:");
        try{
        int[] frequency=new int[11];
        for(int[] studentgrade:grades){
            for(int grade:studentgrade){
              ++frequency[grade/10];
            }
        }
        for(int i=0;i<frequency.length;i++){
            if(i==10){
              System.out.printf("%5d: ",100);
            }
            else{
              System.out.printf("%02d-%02d: ",
              i*10,i*10+9);
            }
            //print bar of asterisks:
              for(int stars=0;stars<frequency[i];i++){
                System.out.print("*");
           }
              System.out.println();
        }
    }
    catch(Exception e){
        System.out.println("An error Occured.");
    }
    }
    public void outputGrades(){
        System.out.printf("The Grades are:%n%n");
        System.out.print("              ");
        for(int test=0;test<grades[0].length;test++)
          System.out.printf("Test %d ",test+1);

          System.out.println("Average");

        for(int student=0;student<grades.length;student++){
            System.out.printf("Student %2d ",  student+1);

            for(int test: grades[student])
             System.out.printf("%8d",test);

             double avg=getAverage(grades[student]);
             System.out.printf("%9.2f%n",avg);
        }
    }
}//end class Gradebook
