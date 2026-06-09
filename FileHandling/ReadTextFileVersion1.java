import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class ReadTextFileVersion1 {
    public static void main(String[] args) {
        try{
            //creating an object of class 'File'.
        File myFile = new File("Notepad.txt");
        Scanner scan = new Scanner(myFile);//read the data from "myFile" file.
        //scan.nextLine();
        while(scan.hasNextLine()){//hasNext()=>it checks that is there any next line available for reading a data.
            String line = scan.nextLine();//nextLine()=>tells that the input is delimited by a new Line. //read the currentLine of the file using Scanner object.
            System.out.println(line);
        }
        scan.close();//close the scanner obj so that no resource is leak.
        }
        catch(FileNotFoundException e){
            System.out.println("File not Found!Try again later");
        }



    }
}
