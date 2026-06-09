public class transformNotoString {
    public static void transformToString(int n, String newString, String str, int idx) {
        if (idx == -1) {
            System.out.println(
                    "\n \t \t \t \t \t \t \t The Given Integer in words is:" + "\n \t \t \t \t \t \t \t " + newString);
            return;
        }
        char currChar = str.charAt(idx);
        switch (currChar) {
            case '0':
                newString += "zero ";
                transformToString(n, newString, str, --idx);
                break;
            case '1':
                newString += "one ";
                transformToString(n, newString, str, --idx);
                break;
            case '2':
                newString += "two ";
                transformToString(n, newString, str, --idx);
                break;
            case '3':
                newString += "three ";
                transformToString(n, newString, str, --idx);
                break;
            case '4':
                newString += "four ";
                transformToString(n, newString, str, --idx);
                break;
            case '5':
                newString += "five ";
                transformToString(n, newString, str, --idx);
                break;
            case '6':
                newString += "six ";
                transformToString(n, newString, str, --idx);
                break;
            case '7':
                newString += "seven ";
               transformToString(n, newString, str, --idx);
                break;
            case '8':
                newString += "eight ";
                transformToString(n, newString, str, --idx);
                break;
            case '9':
                newString += "nine ";
                transformToString(n, newString, str, --idx);
                break;

        }
    }

    // method to reverse the integer:
    public static String reverseInteger(int n, String oldString) {
        if (n == 0) {
            return oldString;
        }
        int lastDigit = n % 10;
        oldString += lastDigit;
        return reverseInteger(n / 10, oldString);
    }

    public static void main(String args[]) {
        System.out.println(
                "\n \t \t \t \t \t \t Program to process an Integer and print out its digits in words using recursion:...");
        System.out.println(
                "\n \t \t \t \t \t \t======================================================================================");
        java.util.Scanner read = new java.util.Scanner(System.in);
        // read an integer:
        System.out.println("\n \t \t \t \t \t \t \t Enter an Integer:...");
        int n = read.nextInt();
        String newString = "";// create a string for storing the integer digits in words.
        String revStr = reverseInteger(n, "");
        transformToString(n, newString, revStr, revStr.length() - 1);

    }
}