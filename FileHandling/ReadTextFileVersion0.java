import java.util.Scanner;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.NoSuchElementException;
import java.lang.IllegalStateException;
public class ReadTextFileVersion0{
    public static Scanner read;
    public static void main(String[] args)
    {
        openFile();
        readRecords();
        closeFile();
    }
    //open file index.html:
    public static void openFile()
    {
        try{
            input=new Scanner(Paths.get(Notepad.txt));
        }
        catch(IOException ioException)
        {
            System.err.println("Error Opening file.Terminating");
            System.exit(1);
        }
    }
    //read record from file:
    public static void readRecords(){
        String content=input.readline();
        try{
        while(input.hasNext())
        {
            System.out.println(content);
        }
    }
    
    catch(NoSuchElementException elementexception){
        System.err.println("Can't Open file");
    }
    }
    //close file:
    public static void closeFile(){
        if(input!=null)
        input.close();
    }
    
}