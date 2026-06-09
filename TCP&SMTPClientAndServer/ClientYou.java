// import java.io.BufferedReader;
// import java.io.BufferedWriter;
// import java.io.InputStreamReader;
// import java.io.OutputStreamWriter;
 import java.net.Socket;
import java.io.*;
import java.util.Scanner;
public class ClientYou{
    public static void main(String[] args){
        Socket socket=null;
        BufferedReader bufferedreader=null;
        BufferedWriter bufferedwriter=null;
        InputStreamReader inputstreamreader=null;
        OutputStreamWriter outputstreamwriter=null;
        try{
            socket=new Socket("localhost",1234);
            inputstreamreader=new InputStreamReader(socket.getInputStream());
            outputstreamwriter=new OutputStreamWriter(socket.getOutputStream());
            bufferedreader=new BufferedReader(inputstreamreader);
            bufferedwriter=new BufferedWriter(outputstreamwriter);
            Scanner scan=new Scanner(System.in);
            while(true){
                String msgtosend=scan.nextLine();
                bufferedwriter.write(msgtosend);
                bufferedwriter.newLine();
                bufferedwriter.flush();
                System.out.println("Server:"+bufferedreader.readLine());
                if(msgtosend.equalsIgnoreCase("Bye"));
                  break;

            }
        }
        catch(IOException e){
         e.printStackTrace();
         }
         finally{
            try{
            if(socket!=null)
              socket.close();
            if(inputstreamreader!=null)
              inputstreamreader.close();
            if(outputstreamwriter!=null)
              outputstreamwriter.close();
            if(bufferedreader!=null)
              bufferedreader.close();
            if(bufferedwriter!=null)
              bufferedwriter.close();
         }
         catch(IOException e){
          e.printStackTrace();
         }
        }

    }
}