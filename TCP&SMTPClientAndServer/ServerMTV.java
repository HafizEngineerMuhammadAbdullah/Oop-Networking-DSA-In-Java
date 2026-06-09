import java.io.BufferedReader;
import java.io.IOException;
import java.net.Socket;
import java.net.ServerSocket;
import java.io.InputStreamReader;
import java.util.Scanner;
import java.io.PrintWriter;
import java.util.ArrayList;
public class ServerMTV{
    Scanner cin=new Scanner(System.in);
    public static void main(String[] args){
       ServerSocket chat_Room_Server;
       try{
          chat_Room_Server = new ServerSocket(9090);
          System.out.println("Server made Successfully");
          while(true){
             System.out.println("Waiting for Connection...");
             Socket clientSocket = chat_Room_Server.accept();
             System.out.println("Client Connected!");
             HandleClients client=new HandleClients(clientSocket);
             client.start();
          } 
       }
       catch(Exception e){
             System.err.println("An Error Occurred.");
             e.printStackTrace();
         }

    }
}
class HandleClients extends Thread{
        Socket clientSocket;
        String clientName;
        BufferedReader clientIn;
        PrintWriter clientOut;
        static ArrayList<Socket> allClients;
        //parameterized constructor;
        HandleClients(Socket cs) throws IOException{
           clientSocket = cs;
           allClients.add(cs);
           clientIn = new BufferedReader(new InputStreamReader(cs.getInputStream()));
           clientOut = new PrintWriter(cs.getOutputStream(),true);
        }

        @Override
        public void run(){
           try{
              this.clientName = this.clientIn.readLine();
              System.out.println(clientName);
         } catch(IOException e){
               e.printStackTrace();
         }

         String message = "";
         while(!(message.equalsIgnoreCase("quit"))){
            try{
               message = this.clientIn.readLine();
               System.out.println(clientName+">>:"+message);
            } catch(IOException e){
                e.printStackTrace();
            }
         }

        }
}