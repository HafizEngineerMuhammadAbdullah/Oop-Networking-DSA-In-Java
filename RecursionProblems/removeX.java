public class removeX {
    public static void RemoveX(String str, int idx, String newString) {
        // base case
        if (idx == str.length()) {
            System.out.println("\n \t \t \t \t \t \t The new String after removing all the 'x' is: "
                    + "\n \t \t \t \t \t \t \t " + newString);
            return;
        }
        char currChar = str.charAt(idx);// time complexity->O(n).
        if (currChar == 'x') {
            RemoveX(str, ++idx, newString);// recursive step
        } else {
            newString += currChar;
            RemoveX(str, ++idx, newString);// recursion step
        }

    }

    public static void main(String[] args) {
        System.out.println("\n \t \t \t \t \t \t \t Program to remove all 'x' from the String:...");
        System.out.println("\n \t \t \t \t \t \t \t==================================================");
        java.util.Scanner read = new java.util.Scanner(System.in);
        System.out.println("\n \t \t \t \t \t \t Enter any String:...");
        String str = read.nextLine();
        String newString = "";
        int idx = 0;
        RemoveX(str, idx, newString);

    }
}