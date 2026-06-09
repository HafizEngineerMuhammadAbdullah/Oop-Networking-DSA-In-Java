import java.util.Scanner;
import java.net.Socket;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.net.UnknownHostException;

public class ClientMTV{
    public static void main(String[] args) throws UnknownHostException,IOException{
          Socket cs = new Socket("localhost",9090);

          System.out.println("Connected Successfully!");
          Scanner inp = new Scanner(System.in);
          BufferedReader ServerIn = new BufferedReader(new InputStreamReader(cs.getInputStream()));
          PrintWriter ServerOut = new PrintWriter(cs.getOutputStream(),true);
          System.out.println("Enter your name:");
          String name = inp.nextLine();
          ServerOut.println(name);

          System.out.print("Message:");
          String message = inp.nextLine();
          while(!(message.equalsIgnoreCase("quit"))){
            ServerOut.println(message);
            System.out.print("Message:");
              message = inp.nextLine();
          }
 
    }
}