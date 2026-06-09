import java.util.Random;
import java.util.Scanner;

//program to roll a six-sided die 60,000,000 times.
public class RollDie {

    public static void main(String[] args) {
        System.out.println("\n \t \t \t \t \t \t \t \t Program to Roll a Die '60,000,000' times ");
        System.out.println("\n \t \t \t \t \t \t \t \t============================================");

        Scanner scan = new Scanner(System.in);
        // object random numbers will produce deterministic values.
        Random randomNo = new Random();
        int frequency1 = 0;// count of 1's rolled.
        int frequency2 = 0;// count of 2's rolled.
        int frequency3 = 0;// count of 3's rolled.
        int frequency4 = 0;// count of 4's rolled.
        int frequency5 = 0;// count of 5's rolled.
        int frequency6 = 0;// count of 6's rolled.
        // tally counts for 60,000,000 rolls of a die.
        for (int i = 1; i <= 60000000; ++i) {
            int face = 1 + randomNo.nextInt(6);// range from 1-6
            switch (face) {
                case 1:
                    ++frequency1;// increment the 1's counter.
                    break;
                case 2:
                    ++frequency2;// increment the 2's counter.
                    break;
                case 3:
                    ++frequency3;// increment the 3's counter.
                    break;
                case 4:
                    ++frequency4;// increment the 4's counter.
                    break;
                case 5:
                    ++frequency5;// increment the 5's counter.
                    break;
                case 6:
                    ++frequency6;// increment the 6's counter.
                    break;
            }
        }
        System.out.println("Face \t Frequency");// output headers
        System.out.printf(" 1 \t %d %n 2 \t %d %n 3 \t %d %n 4 \t %d %n 5 \t %d %n 6 \t %d %n",
                frequency1, frequency2, frequency3, frequency4, frequency5, frequency6);
    }
}
