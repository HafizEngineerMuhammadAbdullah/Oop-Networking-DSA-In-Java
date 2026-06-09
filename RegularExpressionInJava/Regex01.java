import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Regex01 {
    public static void main(String[] args) {
        String whatToSearch = "//d{1,2}-//d{1,2}-//d{2}|//d{1,2}-//d{1,2}-//d{4}";
        String textToSearchIn = "Today is 03-09-2025 or 3-9-25";
        // firstly,compile the pattern.
        Pattern pattern = Pattern.compile(whatToSearch);// call the static method "compile" of class Pattern
        // then,create a matcherObj.
        Matcher matcherObj = pattern.matcher(textToSearchIn);
        boolean matchFound = matcherObj.find();
        while (matchFound) {
            System.out.println("Match found at index" + matcherObj.start() + ":" + matcherObj.group());
        }

    }
}